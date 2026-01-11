package com.marc.apiproyecto.utils;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class ApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .components(new Components())
                .info(new Info().title("API")
                        .description("API de mi app")
                        .contact(new Contact()
                                .name("Marc")
                                .email("crazydraco24@outlook.com"))
                        .version("1.0"));
    }
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}