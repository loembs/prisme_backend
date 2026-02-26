package prisme.media.prisme_back.services;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import prisme.media.prisme_back.config.YoutubeProperties;
import prisme.media.prisme_back.data.enums.VideoStorageType;
import prisme.media.prisme_back.data.models.Video;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Récupère les vidéos depuis YouTube Data API v3 (playlist ou chaîne).
 * Pour une architecture plus robuste, un stockage AWS pourra remplacer/compléter.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class YoutubeService {

    private static final String YOUTUBE_API_BASE = "https://www.googleapis.com/youtube/v3";
    private static final Pattern DURATION_PATTERN = Pattern.compile("PT(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?");

    private final YoutubeProperties youtubeProperties;
    private final RestTemplate restTemplate;

    public List<Video> fetchVideosFromPlaylist(String playlistId) {
        String apiKey = youtubeProperties.getApiKey();
        if (apiKey == null || apiKey.isBlank()) {
            log.warn("YouTube API key not configured. Set youtube.api-key in application.properties.");
            return List.of();
        }

        List<String> videoIds = new ArrayList<>();
        String url = YOUTUBE_API_BASE + "/playlistItems?part=snippet&playlistId=" + playlistId + "&maxResults=50&key=" + apiKey;
        try {
            JsonNode root = restTemplate.getForObject(url, JsonNode.class);
            if (root == null || !root.has("items")) return List.of();
            for (JsonNode item : root.get("items")) {
                JsonNode sid = item.path("snippet").path("resourceId").path("videoId");
                if (!sid.isMissingNode()) videoIds.add(sid.asText());
            }
        } catch (Exception e) {
            log.error("YouTube playlistItems error: {}", e.getMessage());
            return List.of();
        }

        if (videoIds.isEmpty()) return List.of();
        return fetchVideoDetails(apiKey, videoIds);
    }

    /** Récupère l'ID de la playlist "uploads" d'une chaîne puis charge les vidéos */
    public List<Video> fetchVideosFromChannel(String channelId) {
        String apiKey = youtubeProperties.getApiKey();
        if (apiKey == null || apiKey.isBlank()) {
            log.warn("YouTube API key not configured.");
            return List.of();
        }
        String url = YOUTUBE_API_BASE + "/channels?part=contentDetails&id=" + channelId + "&key=" + apiKey;
        try {
            JsonNode root = restTemplate.getForObject(url, JsonNode.class);
            if (root == null || !root.has("items") || root.get("items").isEmpty()) return List.of();
            JsonNode uploads = root.get("items").get(0).path("contentDetails").path("relatedPlaylists").path("uploads");
            if (uploads.isMissingNode()) return List.of();
            String playlistId = uploads.asText();
            return fetchVideosFromPlaylist(playlistId);
        } catch (Exception e) {
            log.error("YouTube channels error: {}", e.getMessage());
            return List.of();
        }
    }

    private List<Video> fetchVideoDetails(String apiKey, List<String> videoIds) {
        String ids = String.join(",", videoIds);
        String url = YOUTUBE_API_BASE + "/videos?part=snippet,contentDetails,statistics&id=" + ids + "&key=" + apiKey;
        List<Video> result = new ArrayList<>();
        try {
            JsonNode root = restTemplate.getForObject(url, JsonNode.class);
            if (root == null || !root.has("items")) return result;
            for (JsonNode item : root.get("items")) {
                Video v = mapYoutubeItemToVideo(item);
                if (v != null) result.add(v);
            }
        } catch (Exception e) {
            log.error("YouTube videos details error: {}", e.getMessage());
        }
        return result;
    }

    private Video mapYoutubeItemToVideo(JsonNode item) {
        try {
            String videoId = item.path("id").asText();
            JsonNode sn = item.path("snippet");
            String title = sn.path("title").asText("");
            String description = sn.path("description").asText("");
            String publishedAtStr = sn.path("publishedAt").asText(null);
            LocalDateTime publishedAt = null;
            if (publishedAtStr != null) {
                publishedAt = LocalDateTime.ofInstant(Instant.parse(publishedAtStr), ZoneId.systemDefault());
            }
            JsonNode thumb = sn.path("thumbnails");
            String thumbnail = thumb.path("high").path("url").asText(thumb.path("medium").path("url").asText(thumb.path("default").path("url").asText("")));

            String durationIso = item.path("contentDetails").path("duration").asText("PT0S");
            String duration = parseIsoDuration(durationIso);
            long views = item.path("statistics").path("viewCount").asLong(0L);

            Video video = new Video();
            video.setTitle(title);
            video.setDescription(description);
            video.setThumbnail(thumbnail);
            video.setVideoUrl("https://www.youtube.com/embed/" + videoId);
            video.setExternalId(videoId);
            video.setStorageType(VideoStorageType.YOUTUBE);
            video.setCategory("Actualités"); // ou extraire des tags YouTube si besoin
            video.setViews(views);
            video.setDuration(duration);
            video.setPublishedAt(publishedAt);
            return video;
        } catch (Exception e) {
            log.warn("Skip YouTube item: {}", e.getMessage());
            return null;
        }
    }

    /** PT1H2M10S -> 1:02:10 ou 62:10 */
    private String parseIsoDuration(String iso) {
        if (iso == null || iso.isEmpty()) return "0:00";
        Matcher m = DURATION_PATTERN.matcher(iso);
        if (!m.find()) return "0:00";
        int h = groupInt(m, 1);
        int min = groupInt(m, 2);
        int sec = groupInt(m, 3);
        if (h > 0) return String.format("%d:%02d:%02d", h, min, sec);
        if (min > 0) return String.format("%d:%02d", min, sec);
        return String.format("0:%02d", sec);
    }

    private int groupInt(Matcher m, int group) {
        String s = m.group(group);
        return s != null ? Integer.parseInt(s) : 0;
    }
}
