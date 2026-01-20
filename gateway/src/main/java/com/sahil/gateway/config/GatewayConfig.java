package com.sahil.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("job-service", r -> r
                        .path("/jobs/**")
                        .uri("http://jobms:8082"))
                .route("company-service", r -> r
                        .path("/companies/**")
                        .uri("http://companyms:8081"))
                .route("review-service", r -> r
                        .path("/reviews/**")
                        .uri("http://reviewms:8083"))
                // 1. Eureka Dashboard Route (Requires Path Rewriting)
                .route("eureka-server-dashboard", r -> r
                        .path("/eureka/**")
                        .filters(f -> f.rewritePath("/eureka/(?<remaining>.*)", "/${remaining}"))
                        .uri("http://eureka-server:8761"))

                // 2. Eureka Static Assets Route (CRITICAL FIX: No Path Rewriting Needed)
                .route("eureka-server-static", r -> r
                        // This matches paths the Eureka dashboard uses for CSS/JS/images
                        .path("/eureka/**")
                        .uri("http://eureka-server:8761"))

                .build();
    }
}



// .route("job-service", r -> r
//        .path("/jobs/**")
//                        .uri("lb://job-service"))
//        .route("company-service", r -> r
//        .path("/companies/**")
//                        .uri("lb://company-service"))
//        .route("review-service", r -> r
//        .path("/reviews/**")
//                        .uri("lb://review-service"))
//        // 1. Eureka Dashboard Route (Requires Path Rewriting)
//        .route("eureka-server-dashboard", r -> r
//        .path("/eureka/**")
//                        .filters(f -> f.rewritePath("/eureka/(?<remaining>.*)", "/${remaining}"))
//        .uri("http://localhost:8761"))
//
//        // 2. Eureka Static Assets Route (CRITICAL FIX: No Path Rewriting Needed)
//        .route("eureka-server-static", r -> r
//        // This matches paths the Eureka dashboard uses for CSS/JS/images
//        .path("/eureka/**")
//                        .uri("http://localhost:8761"))
//
//        .build();