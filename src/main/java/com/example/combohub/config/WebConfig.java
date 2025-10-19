package com.example.combohub.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // libera todas as rotas
                        .allowedOrigins("http://localhost:5173") // endereço do React
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // libera todos os métodos
                        .allowedHeaders("*") // libera todos os cabeçalhos
                        .allowCredentials(true); // se for usar cookies/session
            }
        };
    }
}
