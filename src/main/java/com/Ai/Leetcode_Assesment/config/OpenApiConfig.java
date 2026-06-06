package com.Ai.Leetcode_Assesment.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("LeetCode Tracker API")
                        .description(
                                "Backend for LeetCode " +
                                        "Weekly Assessment Tracker")
                        .version("1.0"))
                .addSecurityItem(
                        new SecurityRequirement()
                                .addList("Bearer Auth"))
                .components(new Components()
                        .addSecuritySchemes(
                                "Bearer Auth",
                                new SecurityScheme()
                                        .name("Bearer Auth")
                                        .type(SecurityScheme
                                                .Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")));
    }
}