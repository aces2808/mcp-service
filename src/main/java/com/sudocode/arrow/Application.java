package com.sudocode.arrow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.reactive.config.EnableWebFlux;

/**
 * Main Spring Boot application class for MCP Service
 * Following Clean Architecture principles with layers:
 * - Domain: Core business logic (entities, repository interfaces)
 * - Application: Use cases and DTOs
 * - Infrastructure: External concerns (repository implementations)
 * - Presentation: Controllers and exception handling
 */
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

}
