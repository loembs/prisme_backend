package prisme.media.prisme_back.web.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import prisme.media.prisme_back.data.models.Video;
import prisme.media.prisme_back.services.VideoService;
import prisme.media.prisme_back.utils.VideoMapper;
import prisme.media.prisme_back.web.dto.request.YoutubeSyncRequest;
import prisme.media.prisme_back.web.dto.response.VideoResponseDto;

import java.util.List;

/**
 * API vidéos pour la plateforme Prisme Media (actualités).
 * Réponses alignées sur le frontend (VideoProps).
 */
@RestController
@RequestMapping("/api/videos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VideoController {
    private final VideoService videoService;

    @GetMapping
    public List<VideoResponseDto> getAllVideos() {
        return videoService.getAllVideosDto();
    }

    @GetMapping("/latest")
    public List<VideoResponseDto> getLatestVideos() {
        return videoService.getLatestVideosDto();
    }

    @GetMapping("/trending")
    public List<VideoResponseDto> getTrendingVideos() {
        return videoService.getTrendingVideosDto();
    }

    @GetMapping("/search")
    public List<VideoResponseDto> search(@RequestParam(required = false) String q) {
        return videoService.searchDto(q);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VideoResponseDto> getVideoById(@PathVariable Long id) {
        return videoService.getVideoByIdDto(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{category}")
    public List<VideoResponseDto> getVideosByCategory(@PathVariable String category) {
        return videoService.getVideosByCategoryDto(category);
    }

    @PostMapping
    public VideoResponseDto createVideo(@RequestBody Video video) {
        Video created = videoService.createVideo(video);
        return VideoMapper.toDto(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VideoResponseDto> updateVideo(@PathVariable Long id, @RequestBody Video videoDetails) {
        try {
            Video updated = videoService.updateVideo(id, videoDetails);
            return ResponseEntity.ok(VideoMapper.toDto(updated));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVideo(@PathVariable Long id) {
        videoService.deleteVideo(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Synchronise les vidéos depuis YouTube (playlist ou chaîne).
     * Body: { "playlistId": "..." } ou { "channelId": "..." }
     * Les vidéos sont stockées en base avec storageType=YOUTUBE (préparation future AWS).
     */
    @PostMapping("/sync/youtube")
    public List<VideoResponseDto> syncFromYoutube(@RequestBody YoutubeSyncRequest request) {
        return videoService.syncFromYoutube(
                request != null ? request.getPlaylistId() : null,
                request != null ? request.getChannelId() : null
        );
    }
}
