package br.com.modulo2.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;

import javax.crypto.spec.SecretKeySpec;

@Configuration
public class DecodificadorJwtConfig {
    @Bean
    public ReactiveJwtDecoder criarDecodificadorJwt() {
        final String chaveSecreta = "u7x!A$9zLq#2vNf@eR6tYpWmZcXbGdQh";
        final SecretKeySpec chaveEspecifica = new SecretKeySpec(chaveSecreta.getBytes(), "HmacSHA256");
        return NimbusReactiveJwtDecoder.withSecretKey(chaveEspecifica).build();
    }
}