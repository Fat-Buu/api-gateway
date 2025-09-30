//package com.application2.apigateway.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.servlet.function.RouterFunction;
//import org.springframework.web.servlet.function.ServerResponse;
//
//import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.*;
//import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
//import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
//import static org.springframework.web.servlet.function.RequestPredicates.path;
//
//@Configuration(proxyBeanMethods = false)
//public class Routes {
//
//    @Bean
//    public RouterFunction<ServerResponse> backendJavaServiceRoute() {
//        return route("backend-java")
//                .route(path("/application-2/backend-java/**"), http())
//                .before(uri("http://localhost:30000/"))
//                .before(rewritePath("/application-2/backend-java/", "/backend-java/"))
//                .before(addRequestHeader("X-Backend", "Java"))
//                .build();
//    }
//
//}
