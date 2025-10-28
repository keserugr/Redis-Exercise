package com.keserugr.redisexercise.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.ForwardedHeaderFilter;

@Configuration
public class WebInfraConfig {

    @Bean
    public ForwardedHeaderFilter forwardedHeaderFilter() {
        // X-Forwarded-* / Forwarded başlıklarını dikkate al, doğru Link URL'leri üret
        return new ForwardedHeaderFilter();
    }
}

