package prisme.media.prisme_back.web.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import prisme.media.prisme_back.data.models.Article;
import prisme.media.prisme_back.services.ArticleService;
import prisme.media.prisme_back.utils.ArticleMapper;
import prisme.media.prisme_back.web.dto.response.ArticleResponseDto;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ArticleController {
    private final ArticleService articleService;

    @GetMapping
    public List<ArticleResponseDto> getAllArticles() {
        return articleService.getAllArticlesDto();
    }

    @GetMapping("/latest")
    public List<ArticleResponseDto> getLatestArticles() {
        return articleService.getLatestArticlesDto();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArticleResponseDto> getArticleById(@PathVariable Long id) {
        return articleService.getArticleByIdDto(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{category}")
    public List<ArticleResponseDto> getArticlesByCategory(@PathVariable String category) {
        return articleService.getArticlesByCategoryDto(category);
    }

    @PostMapping
    public ArticleResponseDto createArticle(@RequestBody Article article) {
        Article created = articleService.createArticle(article);
        return ArticleMapper.toDto(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ArticleResponseDto> updateArticle(@PathVariable Long id, @RequestBody Article articleDetails) {
        try {
            Article updated = articleService.updateArticle(id, articleDetails);
            return ResponseEntity.ok(ArticleMapper.toDto(updated));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArticle(@PathVariable Long id) {
        articleService.deleteArticle(id);
        return ResponseEntity.noContent().build();
    }
}
