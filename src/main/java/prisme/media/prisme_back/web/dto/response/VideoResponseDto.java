package prisme.media.prisme_back.web.dto.response;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import prisme.media.prisme_back.data.enums.VideoStorageType;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VideoResponseDto {
    private Long id;
    private String title;
    private String description;
    private String thumbnail;
    private String videoUrl;
    private String externalId;
    private VideoStorageType storageType;
    private String category;
    private Long views;
    private String duration;
    private LocalDateTime createdAt;
    private LocalDateTime publishedAt;
}
