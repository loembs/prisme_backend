package prisme.media.prisme_back.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import prisme.media.prisme_back.data.models.Article;
import prisme.media.prisme_back.data.repository.ArticleRepository;
import prisme.media.prisme_back.utils.ArticleMapper;
import prisme.media.prisme_back.web.dto.response.ArticleResponseDto;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ArticleService {
    private final ArticleRepository articleRepository;

    public List<ArticleResponseDto> getAllArticlesDto() {
        return ArticleMapper.toDtoList(articleRepository.findAll());
    }

    public List<ArticleResponseDto> getLatestArticlesDto() {
        return ArticleMapper.toDtoList(articleRepository.findTop10ByOrderByPublishedAtDesc());
    }

    public Optional<ArticleResponseDto> getArticleByIdDto(Long id) {
        return articleRepository.findById(id).map(ArticleMapper::toDto);
    }

    public List<ArticleResponseDto> getArticlesByCategoryDto(String category) {
        return ArticleMapper.toDtoList(articleRepository.findByCategory(category));
    }

    public Article createArticle(Article article) {
        return articleRepository.save(article);
    }

    public Article updateArticle(Long id, Article articleDetails) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found with id: " + id));

        article.setTitle(articleDetails.getTitle());
        article.setExcerpt(articleDetails.getExcerpt());
        article.setContent(articleDetails.getContent());
        article.setImage(articleDetails.getImage());
        article.setCategory(articleDetails.getCategory());
        article.setAuthor(articleDetails.getAuthor());
        article.setReadTime(articleDetails.getReadTime());
        article.setPublishedAt(articleDetails.getPublishedAt());
        if (articleDetails.getFeatured() != null) article.setFeatured(articleDetails.getFeatured());
        if (articleDetails.getOrientation() != null) article.setOrientation(articleDetails.getOrientation());
        if (articleDetails.getViews() != null) article.setViews(articleDetails.getViews());
        if (articleDetails.getDuration() != null) article.setDuration(articleDetails.getDuration());
        if (articleDetails.getTags() != null) article.setTags(articleDetails.getTags());

        return articleRepository.save(article);
    }

    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }
}
