package br.com.modulo2.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
public class ConfiguracaoRotas {
    @Bean
    public SecurityWebFilterChain filtroDeSeguranca(ServerHttpSecurity http) {
        return http.csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(autorizacao -> autorizacao
                        .pathMatchers("/modulo2/v1/auth/login/**", "/modulo2/v1/auth/usuario/salvar/**").permitAll().anyExchange().authenticated()
                )
                .oauth2ResourceServer(oauth -> oauth.jwt())
                .build();
    }
}
