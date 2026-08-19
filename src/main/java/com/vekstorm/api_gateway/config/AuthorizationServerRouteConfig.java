package com.vekstorm.api_gateway.config;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.preserveHostHeader;
import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RequestPredicates;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
public class AuthorizationServerRouteConfig {

    @Bean
    public RouterFunction<ServerResponse> authorizationServerRoute(
            @Value("${AUTH_INTERNAL_URL:http://localhost:9000}") String authorizationServerUrl) {
        return route("authorization-server")
                .route(RequestPredicates.path("/oauth2/**")
                        .or(RequestPredicates.path("/login/**"))
                        .or(RequestPredicates.path("/assets/**"))
                        .or(RequestPredicates.path("/favicon.ico"))
                        .or(RequestPredicates.path("/api-docs/**"))
                        .or(RequestPredicates.path("/.well-known/**"))
                        .or(RequestPredicates.path("/api/v1/user/**"))
                        .or(RequestPredicates.path("/api/v1/client/**"))
                        .or(RequestPredicates.path("/api/v1/role/**"))
                        .or(RequestPredicates.path("/api/v1/permission/**")), http())
                .before(uri(authorizationServerUrl))
                .before(preserveHostHeader())
                .build();
    }
}
