package com.vvspickles.vvspickles.Configurations;

import com.vvspickles.vvspickles.Commons.AuthenticationCommons;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class SecutityConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public AuthenticationCommons AuthenticationCommons(RestTemplate restTemplate) {
        return new AuthenticationCommons(restTemplate);
    }
}

