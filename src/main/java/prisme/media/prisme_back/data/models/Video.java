package prisme.media.prisme_back.data.models;

import jakarta.persistence.*;
import lombok.Data;
import prisme.media.prisme_back.data.enums.VideoStorageType;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "video")
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String thumbnail;

    @Column(name = "video_url")
    private String videoUrl;

    /** ID externe (ex: YouTube video ID) pour synchro et embed */
    @Column(name = "external_id")
    private String externalId;

    @Enumerated(EnumType.STRING)
    @Column(name = "storage_type")
    private VideoStorageType storageType;

    private String category;

    private Long views = 0L;

    private String duration;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "published_at")
    private LocalDateTime publishedAt;
}
