package prisme.media.prisme_back.utils;

import prisme.media.prisme_back.data.models.Video;
import prisme.media.prisme_back.web.dto.response.VideoResponseDto;

public final class VideoMapper {

    private VideoMapper() {}

    public static VideoResponseDto toDto(Video video) {
        if (video == null) return null;
        return VideoResponseDto.builder()
                .id(video.getId())
                .title(video.getTitle())
                .description(video.getDescription())
                .thumbnail(video.getThumbnail())
                .videoUrl(video.getVideoUrl())
                .externalId(video.getExternalId())
                .storageType(video.getStorageType())
                .category(video.getCategory())
                .views(video.getViews())
                .duration(video.getDuration())
                .createdAt(video.getCreatedAt())
                .publishedAt(video.getPublishedAt())
                .build();
    }
}
