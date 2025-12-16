package com.simplecash.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;

/**
 * Configuration principale pour l'architecture hexagonale.
 * Tous les beans sont auto-découverts via @Component dans:
 * - application/service (use cases)
 * - adapters/out/persistence/adapter (ports de sortie)
 * - adapters/in/web (controllers)
 */
@Configuration
@ComponentScan(basePackages = {
        "com.simplecash.application.service",
        "com.simplecash.adapters.out.persistence.adapter",
        "com.simplecash.adapters.out.persistence.mapper",
        "com.simplecash.adapters.in.web",
        "com.simplecash.mapper"
})
public class HexagonalArchitectureConfig {
    // Configuration sans beans explicites car tout est annoté avec @Service, @Component, @Repository, etc.
}
