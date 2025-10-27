package com.vvspickles.vvspickles.Commons;

import com.vvspickles.vvspickles.DTOs.UserDto;
import org.springframework.http.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;


public class AuthenticationCommons {
    public RestTemplate restTemplate;
    public AuthenticationCommons(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Boolean validateToken(String token){
        if(token == null){
            return null;
        }

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);

        // create http entity with headers
        HttpEntity<String> entity = new HttpEntity<>(headers);


        try {
            ResponseEntity<Boolean> response = restTemplate.exchange(
                    "http://localhost:8081/users/validate",
                    HttpMethod.POST,
                    entity,
                    Boolean.class
            );
            return response.getBody();

        } catch (HttpClientErrorException | HttpServerErrorException ex) {
            String errorBody = String.valueOf(ex);
            return null;
        } catch (RestClientException ex) {
            return null;
        }

    }

}
