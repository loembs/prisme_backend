package prisme.media.prisme_back.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import prisme.media.prisme_back.data.models.Article;
import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findByCategory(String category);

    List<Article> findTop10ByOrderByPublishedAtDesc();
}
