package com.keserugr.redisexercise.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.web.config.PageableHandlerMethodArgumentResolverCustomizer;

@Configuration
public class PageableConfig {

    @Bean
    public PageableHandlerMethodArgumentResolverCustomizer pageableCustomizer() {
        return resolver -> {
            resolver.setMaxPageSize(200);                        // üst sınır
            resolver.setOneIndexedParameters(false);             // 0-based
            resolver.setFallbackPageable(PageRequest.of(0, 20)); // varsayılan
        };
    }
}

