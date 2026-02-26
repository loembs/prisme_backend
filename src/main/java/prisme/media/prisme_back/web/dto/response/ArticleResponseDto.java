package prisme.media.prisme_back.web.dto.response;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArticleResponseDto {
    private Long id;
    private String title;
    private String excerpt;
    private String content;
    private String image;
    private String category;
    private String author;
    private String readTime;
    private LocalDateTime publishedAt;
    private Boolean featured;
    private String orientation;
    private Long views;
    private String duration;
    private List<String> tags;
    private LocalDateTime createdAt;
}
