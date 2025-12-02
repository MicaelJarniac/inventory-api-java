package com.example.inventory.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Inventory API",
                version = "v1",
                description = "Simple in-memory inventory REST API (CRUD) documented with OpenAPI/Swagger UI."
        )
)
public class OpenApiConfig {
}
