package prisme.media.prisme_back.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuration Supabase Auth (compatible avec application.properties).
 * Utilisé par SecurityConfig pour l'URL du webhook.
 */
@Data
@ConfigurationProperties(prefix = "supabase.auth")
public class SupabaseAuthProperties {
    private boolean enabled = true;
    private String url = "https://your-project.supabase.co";
    private String anonKey = "your-anon-key";
    private String serviceRoleKey = "your-service-role-key";
    private String jwtSecret = "your-jwt-secret-base64";
    private boolean autoSyncEnabled = true;
    private String webhookUrl = "/api/webhooks/supabase";
    private String webhookSecret = "";
    private boolean googleOauthEnabled = true;
}
