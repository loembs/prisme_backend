package prisme.media.prisme_back.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import prisme.media.prisme_back.data.models.Video;
import prisme.media.prisme_back.data.repository.VideoRepository;
import prisme.media.prisme_back.utils.VideoMapper;
import prisme.media.prisme_back.web.dto.response.VideoResponseDto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VideoService {
    private final VideoRepository videoRepository;
    private final prisme.media.prisme_back.services.YoutubeService youtubeService;

    public List<VideoResponseDto> getAllVideosDto() {
        return videoRepository.findAll().stream().map(VideoMapper::toDto).collect(Collectors.toList());
    }

    public List<VideoResponseDto> getLatestVideosDto() {
        return videoRepository.findTop10ByOrderByPublishedAtDesc().stream().map(VideoMapper::toDto).collect(Collectors.toList());
    }

    /** Tendances = dernières vidéos (aligné frontend TrendingCarousel) */
    public List<VideoResponseDto> getTrendingVideosDto() {
        return getLatestVideosDto();
    }

    public Optional<VideoResponseDto> getVideoByIdDto(Long id) {
        return videoRepository.findById(id).map(VideoMapper::toDto);
    }

    public List<VideoResponseDto> getVideosByCategoryDto(String category) {
        return videoRepository.findByCategory(category).stream().map(VideoMapper::toDto).collect(Collectors.toList());
    }

    public List<VideoResponseDto> searchDto(String q) {
        if (q == null || q.isBlank()) return getAllVideosDto();
        return videoRepository.searchByTitleOrCategory(q.trim()).stream().map(VideoMapper::toDto).collect(Collectors.toList());
    }

    public Optional<Video> getVideoById(Long id) {
        return videoRepository.findById(id);
    }

    public Video createVideo(Video video) {
        return videoRepository.save(video);
    }

    public Video updateVideo(Long id, Video videoDetails) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found with id: " + id));

        video.setTitle(videoDetails.getTitle());
        video.setDescription(videoDetails.getDescription());
        video.setThumbnail(videoDetails.getThumbnail());
        video.setVideoUrl(videoDetails.getVideoUrl());
        video.setExternalId(videoDetails.getExternalId());
        video.setStorageType(videoDetails.getStorageType());
        video.setCategory(videoDetails.getCategory());
        video.setDuration(videoDetails.getDuration());
        video.setPublishedAt(videoDetails.getPublishedAt());
        if (videoDetails.getViews() != null) video.setViews(videoDetails.getViews());

        return videoRepository.save(video);
    }

    public void deleteVideo(Long id) {
        videoRepository.deleteById(id);
    }

    /**
     * Synchronise les vidéos depuis YouTube (playlist ou chaîne) et les enregistre en base.
     * Les vidéos déjà présentes (même externalId) ne sont pas dupliquées.
     */
    public List<VideoResponseDto> syncFromYoutube(String playlistId, String channelId) {
        List<Video> fromYoutube = new ArrayList<>();
        if (playlistId != null && !playlistId.isBlank()) {
            fromYoutube = youtubeService.fetchVideosFromPlaylist(playlistId.trim());
        } else if (channelId != null && !channelId.isBlank()) {
            fromYoutube = youtubeService.fetchVideosFromChannel(channelId.trim());
        }
        List<VideoResponseDto> created = new ArrayList<>();
        for (Video v : fromYoutube) {
            if (v.getExternalId() != null && videoRepository.findByExternalId(v.getExternalId()).isEmpty()) {
                Video saved = videoRepository.save(v);
                created.add(VideoMapper.toDto(saved));
            }
        }
        return created;
    }
}
