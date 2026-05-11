package com.educonnect.apigateway.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class GatewayConfig {

    private static final Logger logger = LoggerFactory.getLogger(GatewayConfig.class);

    private final AuthenticationFilter authenticationFilter;

    public GatewayConfig(AuthenticationFilter authenticationFilter) {
        this.authenticationFilter = authenticationFilter;
    }

    /**
     * Programmatic route definitions (supplements application.properties routes).
     * These routes use load balancing via Eureka service names.
     */
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        logger.info("Configuring EduConnect API Gateway routes...");

        return builder.routes()

            // ── IDENTITY SERVICE ─────────────────────────────────────────
            // Public: login & register (no auth filter)
            .route("identity-auth", r -> r
                .path("/api/auth/**")
                .uri("lb://identity-service"))

            // Protected: user management
            .route("identity-users", r -> r
                .path("/api/users/**")
                .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config())))
                .uri("lb://identity-service"))

            // ── CONTENT SERVICE ──────────────────────────────────────────
            .route("content-service", r -> r
                .path("/api/contents/**")
                .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config())))
                .uri("lb://content-service"))

            // ── ASSESSMENT SERVICE ───────────────────────────────────────
            .route("assessment-service", r -> r
                .path("/api/assessments/**")
                .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config())))
                .uri("lb://assessment-service"))

            .route("submission-service", r -> r
                .path("/api/submissions/**")
                .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config())))
                .uri("lb://assessment-service"))

            .route("progress-service", r -> r
                .path("/api/progress/**")
                .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config())))
                .uri("lb://assessment-service"))

            // ── COMPLIANCE SERVICE ───────────────────────────────────────
            .route("compliance-records", r -> r
                .path("/api/compliance/**")
                .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config())))
                .uri("lb://compliance-service"))

            .route("audit-service", r -> r
                .path("/api/audits/**")
                .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config())))
                .uri("lb://compliance-service"))

            // ── STUDENT SERVICE ──────────────────────────────────────
            .route("student-service", r -> r
                .path("/api/students/**")
                .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config())))
                .uri("lb://student-service"))

            // ── COURSE SERVICE ───────────────────────────────────────
            .route("course-service", r -> r
                .path("/api/courses/**")
                .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config())))
                .uri("lb://course-service"))

            // ── REPORTING SERVICE ────────────────────────────────────
            .route("reporting-service", r -> r
                .path("/api/reports/**")
                .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config())))
                .uri("lb://reporting-service"))

            // ── NOTIFICATION SERVICE ─────────────────────────────────
            .route("notification-service", r -> r
                .path("/api/notifications/**")
                .filters(f -> f.filter(authenticationFilter.apply(new AuthenticationFilter.Config())))
                .uri("lb://notification-service"))

            .build();
    }

    /**
     * Global CORS configuration — allows frontend (Angular/React) to call gateway.
     */
    @Bean
    public CorsWebFilter corsWebFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOriginPatterns(List.of("*"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
        config.setAllowedHeaders(List.of("*"));
        config.setExposedHeaders(List.of("Authorization"));
        config.setAllowCredentials(false);
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return new CorsWebFilter(source);
    }
}
