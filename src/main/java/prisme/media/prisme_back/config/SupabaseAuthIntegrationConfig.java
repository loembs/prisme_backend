package prisme.media.prisme_back.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuration d'intégration Supabase Auth.
 * Pour activer l'intégration complète, ajoutez la dépendance Supabase Auth Java
 * et configurez les propriétés supabase.auth.* dans application.properties.
 */
@Slf4j
@Configuration
@RequiredArgsConstructor
@ConditionalOnProperty(name = "supabase.auth.enabled", havingValue = "true")
public class SupabaseAuthIntegrationConfig {

    private final SupabaseAuthProperties supabaseAuthProperties;

    /**
     * WebClient pour les appels HTTP (ex: Supabase Auth API).
     * Dépendance requise: spring-boot-starter-webflux (déjà présente).
     */
    @org.springframework.context.annotation.Bean
    public WebClient supabaseWebClient() {
        return WebClient.builder()
                .baseUrl(supabaseAuthProperties.getUrl() + "/auth/v1")
                .defaultHeader("apikey", supabaseAuthProperties.getAnonKey())
                .build();
    }
}
