package prisme.media.prisme_back.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import prisme.media.prisme_back.data.models.Video;
import java.util.List;
import java.util.Optional;

@Repository
public interface VideoRepository extends JpaRepository<Video, Long> {
    Optional<Video> findByExternalId(String externalId);
    List<Video> findByCategory(String category);

    List<Video> findTop10ByOrderByPublishedAtDesc();

    @Query("SELECT v FROM Video v WHERE LOWER(v.title) LIKE LOWER(CONCAT('%', :q, '%')) OR LOWER(v.category) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<Video> searchByTitleOrCategory(String q);
}
