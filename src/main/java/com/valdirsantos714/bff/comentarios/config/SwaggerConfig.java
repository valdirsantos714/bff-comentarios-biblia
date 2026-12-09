package com.valdirsantos714.bff.comentarios.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI(
            @Value("${openapi.title:${spring.application.name}}") String title,
            @Value("${openapi.description:Backend for frontend para comentários bíblicos}") String description,
            @Value("${openapi.version:1.0.0}") String version
    ) {
        return new OpenAPI().info(new Info()
                .title(title)
                .description(description)
                .version(version));
    }
}
