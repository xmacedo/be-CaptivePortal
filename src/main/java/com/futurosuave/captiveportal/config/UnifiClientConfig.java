package com.futurosuave.captiveportal.config;

import com.futurosuave.captiveportal.service.UnifiAuthorizationClient;
import com.futurosuave.captiveportal.service.UnifiAuthorizationHttpClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class UnifiClientConfig {

    @Bean
    UnifiAuthorizationClient unifiAuthorizationClient(RestClient restClient, UnifiProperties unifiProperties) {
        return new UnifiAuthorizationHttpClient(restClient, unifiProperties);
    }
}
