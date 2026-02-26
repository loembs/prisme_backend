package prisme.media.prisme_back.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "youtube")
public class YoutubeProperties {
    /** Clé API Google (YouTube Data API v3) */
    private String apiKey = "";
}
