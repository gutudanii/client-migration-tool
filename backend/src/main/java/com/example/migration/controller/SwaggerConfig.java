package com.example.migration.controller;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI clientMigrationOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Client Migration API")
                        .description("API documentation for Client Migration Service")
                        .version("1.0.0"));
    }
}
