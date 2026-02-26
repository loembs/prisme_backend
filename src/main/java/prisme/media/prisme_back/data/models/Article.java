package prisme.media.prisme_back.data.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Article pour la plateforme Prisme Media (actualités).
 * Aligné sur le frontend (types Article).
 */
@Entity
@Data
@Table(name = "article")
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String excerpt;

    @Column(columnDefinition = "TEXT")
    private String content;

    private String image;
    private String category;
    private String author;

    @Column(name = "read_time")
    private String readTime;

    @Column(name = "published_at")
    private LocalDateTime publishedAt;

    private Boolean featured;

    /** horizontal | vertical pour l'affichage */
    private String orientation;

    /** Vues (stockage numérique, formatage côté API/frontend) */
    private Long views;

    private String duration;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "article_tags", joinColumns = @JoinColumn(name = "article_id"))
    @Column(name = "tag")
    private List<String> tags = new ArrayList<>();

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
