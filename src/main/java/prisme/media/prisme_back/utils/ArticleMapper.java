package prisme.media.prisme_back.utils;

import prisme.media.prisme_back.data.models.Article;
import prisme.media.prisme_back.web.dto.response.ArticleResponseDto;

import java.util.List;
import java.util.stream.Collectors;

public final class ArticleMapper {

    private ArticleMapper() {}

    public static ArticleResponseDto toDto(Article article) {
        if (article == null) return null;
        return ArticleResponseDto.builder()
                .id(article.getId())
                .title(article.getTitle())
                .excerpt(article.getExcerpt())
                .content(article.getContent())
                .image(article.getImage())
                .category(article.getCategory())
                .author(article.getAuthor())
                .readTime(article.getReadTime())
                .publishedAt(article.getPublishedAt())
                .featured(article.getFeatured())
                .orientation(article.getOrientation())
                .views(article.getViews())
                .duration(article.getDuration())
                .tags(article.getTags())
                .createdAt(article.getCreatedAt())
                .build();
    }

    public static List<ArticleResponseDto> toDtoList(List<Article> articles) {
        if (articles == null) return List.of();
        return articles.stream().map(ArticleMapper::toDto).collect(Collectors.toList());
    }
}
