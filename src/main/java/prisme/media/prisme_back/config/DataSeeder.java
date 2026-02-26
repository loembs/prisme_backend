package prisme.media.prisme_back.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import prisme.media.prisme_back.data.enums.VideoStorageType;
import prisme.media.prisme_back.data.models.Article;
import prisme.media.prisme_back.data.models.Video;
import prisme.media.prisme_back.data.repository.ArticleRepository;
import prisme.media.prisme_back.data.repository.VideoRepository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Charge des données de démo au démarrage (profil dev) si la base est vide.
 */
@Slf4j
@Component
@RequiredArgsConstructor
@Profile("dev")
public class DataSeeder implements CommandLineRunner {

    private final VideoRepository videoRepository;
    private final ArticleRepository articleRepository;

    @Override
    public void run(String... args) {
        if (videoRepository.count() > 0 && articleRepository.count() > 0) {
            log.info("Base déjà alimentée, skip DataSeeder");
            return;
        }
        if (videoRepository.count() == 0) {
            seedVideos();
        }
        if (articleRepository.count() == 0) {
            seedArticles();
        }
    }

    private void seedVideos() {
        LocalDateTime now = LocalDateTime.now();
        List<Video> videos = List.of(
                createVideo("Coupe du Sénégal : Teungueth FC se qualifie avec brio pour les huitièmes",
                        "Reportage sur la qualification de Teungueth FC en coupe du Sénégal.",
                        "https://images.unsplash.com/photo-1574629810360-7efbbe195018?auto=format&fit=crop&q=80&w=1000",
                        "https://www.youtube.com/embed/dQw4w9WgXcQ", "vid1", "Sport", "04:23", 125000L, now.minusHours(2)),
                createVideo("Festival de la Kora : Les mélodies ancestrales enchantent le Grand Théâtre",
                        "Une soirée magique au Grand Théâtre de Dakar.",
                        "https://images.unsplash.com/photo-1493225255756-d9584f8606e9?auto=format&fit=crop&q=80&w=1000",
                        "https://www.youtube.com/embed/dQw4w9WgXcQ", "vid2", "Culture", "08:15", 45000L, now.minusHours(5)),
                createVideo("Commerce : Le Sénégal signe un accord historique de 630 millions d'euros avec l'ITFC",
                        "Signature d'un accord commercial majeur.",
                        "https://images.unsplash.com/photo-1454165833767-027ffea9e77b?auto=format&fit=crop&q=80&w=1000",
                        "https://www.youtube.com/embed/dQw4w9WgXcQ", "vid3", "Économie", "05:45", 89000L, now.minusDays(1)),
                createVideo("JOJ Dakar 2026 : Ayo, la mascotte officielle, part à la rencontre des jeunes",
                        "Une immersion dans les coulisses des JOJ Dakar 2026.",
                        "https://res.cloudinary.com/dlna2kuo1/image/upload/v1770895490/JOJ_irk16p.jpg",
                        "https://www.youtube.com/embed/dQw4w9WgXcQ", "vid4", "Sport", "03:30", 250000L, now.minusDays(2)),
                createVideo("Innovation : L'IA au service de la production audiovisuelle sénégalaise",
                        "Comment l'intelligence artificielle transforme la production média au Sénégal.",
                        "https://images.unsplash.com/photo-1485827404703-89b55fcc595e?auto=format&fit=crop&q=80&w=1000",
                        null, "vid5", "Tech", "12:00", 56000L, now.minusDays(3)),
                createVideo("Casamance : Le tourisme culturel en plein essor grâce aux festivals locaux",
                        "Le boom du tourisme culturel en Casamance.",
                        "https://images.unsplash.com/photo-1523438885200-e635ba2c371e?auto=format&fit=crop&q=80&w=1000",
                        null, "vid6", "Culture", "06:10", 34000L, now.minusDays(4)),
                createVideo("Dakar Fashion Week : Les créateurs locaux redéfinissent l'élégance africaine",
                        "Défilés et créateurs à la Fashion Week de Dakar.",
                        "https://images.unsplash.com/photo-1490481651871-ab68de25d43d?auto=format&fit=crop&q=80&w=1000",
                        null, "vid7", "Lifestyle", "09:20", 12000L, now.minusWeeks(1)),
                createVideo("Infrastructures : Les grands chantiers du Plan de Redressement avancent à grand pas",
                        "Bilan des chantiers d'infrastructures au Sénégal.",
                        "https://images.unsplash.com/photo-1541888941257-e81a8d97de74?auto=format&fit=crop&q=80&w=1000",
                        null, "vid8", "Économie", "15:45", 78000L, now.minusWeeks(1)),
                createVideo("EXCLUSIF : Dans les coulisses de la préparation des JOJ Dakar 2026",
                        "Une immersion inédite dans les infrastructures et l'organisation du premier événement olympique sur le sol africain.",
                        "https://res.cloudinary.com/dlna2kuo1/image/upload/v1770895490/JOJ_irk16p.jpg",
                        "https://www.youtube.com/embed/dQw4w9WgXcQ", "vid9", "Sport", "25:00", 500000L, now)
        );
        videoRepository.saveAll(videos);
        log.info("DataSeeder: {} vidéos insérées", videos.size());
    }

    private Video createVideo(String title, String desc, String thumb, String videoUrl, String extId,
                             String category, String duration, long views, LocalDateTime publishedAt) {
        Video v = new Video();
        v.setTitle(title);
        v.setDescription(desc);
        v.setThumbnail(thumb);
        v.setVideoUrl(videoUrl);
        v.setExternalId(extId);
        v.setStorageType(VideoStorageType.YOUTUBE);
        v.setCategory(category);
        v.setDuration(duration);
        v.setViews(views);
        v.setPublishedAt(publishedAt);
        return v;
    }

    private void seedArticles() {
        LocalDateTime base = LocalDateTime.now().minusDays(12);
        List<Article> articles = List.of(
                createArticle("Le Sénégal lance un nouveau programme de transformation digitale",
                        "Le gouvernement sénégalais annonce un investissement majeur dans les infrastructures numériques pour accélérer la transformation digitale du pays.",
                        "https://images.unsplash.com/photo-1451187580459-43490279c0fa?auto=format&fit=crop&q=80&w=1000",
                        "Technologie", "Aminata Diallo", "5 min", base.plusDays(1), true),
                createArticle("La Grande Muraille Verte : Un espoir pour le Sahel",
                        "Le projet ambitieux de reforestation avance malgré les défis climatiques et économiques de la région.",
                        "https://images.unsplash.com/photo-1542601906990-b4d3fb778b09?auto=format&fit=crop&q=80&w=1000",
                        "Environnement", "Moussa Sow", "8 min", base.plusDays(2), false),
                createArticle("L'économie africaine en pleine croissance malgré les défis mondiaux",
                        "Les experts prévoient une croissance soutenue pour plusieurs pays africains dans les années à venir.",
                        "https://images.unsplash.com/photo-1526304640581-d334cdbbf45e?auto=format&fit=crop&q=80&w=1000",
                        "Économie", "Fatou Ndiaye", "6 min", base.plusDays(3), false),
                createArticle("Le football sénégalais brille sur la scène internationale",
                        "Les Lions de la Téranga continuent d'impressionner avec leurs performances exceptionnelles.",
                        "https://images.unsplash.com/photo-1579952363873-27f3bade9f55?auto=format&fit=crop&q=80&w=1000",
                        "Sport", "Ibrahima Fall", "4 min", base.plusDays(4), false),
                createArticle("La médecine traditionnelle africaine reconnue par l'OMS",
                        "L'Organisation Mondiale de la Santé reconnaît officiellement l'importance de la médecine traditionnelle africaine.",
                        "https://images.unsplash.com/photo-1505751172876-fa1923c5c528?auto=format&fit=crop&q=80&w=1000",
                        "Santé", "Dr. Aïssatou Diop", "7 min", base.plusDays(5), false),
                createArticle("Le festival de musique de Dakar attire des artistes du monde entier",
                        "La capitale sénégalaise devient un hub culturel majeur avec son festival annuel de musique.",
                        "https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?auto=format&fit=crop&q=80&w=1000",
                        "Culture", "Cheikh Dieng", "5 min", base.plusDays(6), false),
                createArticle("Sommet de l'Union Africaine : Les leaders discutent de l'avenir du continent",
                        "Les chefs d'État africains se réunissent pour discuter des enjeux majeurs de développement et de coopération.",
                        "https://images.unsplash.com/photo-1523961131990-5ea7c61b2107?auto=format&fit=crop&q=80&w=1000",
                        "Afrique", "Mariama Sy", "10 min", base.plusDays(7), false),
                createArticle("Innovation : Des startups africaines révolutionnent l'agriculture",
                        "Les nouvelles technologies transforment l'agriculture traditionnelle et améliorent les rendements.",
                        "https://images.unsplash.com/photo-1625246333195-78d9c38ad449?auto=format&fit=crop&q=80&w=1000",
                        "Technologie", "Khadija Touré", "7 min", base.plusDays(8), false)
        );
        articleRepository.saveAll(articles);
        log.info("DataSeeder: {} articles insérés", articles.size());
    }

    private Article createArticle(String title, String excerpt, String image, String category,
                                 String author, String readTime, LocalDateTime publishedAt, boolean featured) {
        Article a = new Article();
        a.setTitle(title);
        a.setExcerpt(excerpt);
        a.setImage(image);
        a.setCategory(category);
        a.setAuthor(author);
        a.setReadTime(readTime);
        a.setPublishedAt(publishedAt);
        a.setFeatured(featured);
        a.setViews(1000L + (long) (Math.random() * 50000));
        return a;
    }
}
