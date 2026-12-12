package com.winwin.auth_api.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class DataApiConfig {

    @Value("${data.api.url}")
    private String dataApiUrl;

    @Bean
    public RestClient dataApiRestClient() {
        return RestClient.create(dataApiUrl);
    }
}