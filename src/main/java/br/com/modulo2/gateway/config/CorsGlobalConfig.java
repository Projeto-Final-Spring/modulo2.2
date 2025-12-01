package br.com.modulo2.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class CorsGlobalConfig {
    @Bean
    public CorsWebFilter CorsGlobalConfig () {
        CorsConfiguration regrasCors = new CorsConfiguration();
        regrasCors.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PATCH"));
        regrasCors.setAllowedHeaders(List.of("*"));
        regrasCors.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource origemCors = new UrlBasedCorsConfigurationSource();
        origemCors.registerCorsConfiguration("/**", regrasCors);
        return new CorsWebFilter(origemCors);
    }
}
