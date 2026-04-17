package com.philasande.streakflow.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("StreakFlow - Habit Streak Tracker API")
                        .description("A simple REST API built with Spring Boot to track daily habits and maintain streaks. " +
                                "Created as a learning project while following mentor instructions (CRUD + Swagger).")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Philasande Gumede")
                                .email("your.email@example.com"))  // Change if you want
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT"))
                );
    }
}