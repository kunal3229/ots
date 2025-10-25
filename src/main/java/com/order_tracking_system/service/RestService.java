package com.order_tracking_system.service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;


@Service
public class RestService {

    private final RestTemplate restTemplate;

    public RestService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ResponseEntity<String> getResponseFromService(String url) {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set("Authorization", "Bearer Token");

        HttpEntity http = new HttpEntity<>(httpHeaders);
        ResponseEntity<String> response1 = restTemplate.exchange(url, org.springframework.http.HttpMethod.GET, http, String.class);
        ResponseEntity<String> response = restTemplate.postForEntity(url, http, String.class);
//        restTemplate.getForEntity(url, )
        return ResponseEntity.ok(response.getBody());
    }

    public ResponseEntity<String> getWithQuery(String url, String body) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(url)
                .queryParam("body", body)
                .queryParam("age", 25);

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer Token");


        HttpEntity<?> entity = new HttpEntity<>(headers);
        ResponseEntity<String> response = restTemplate.exchange(builder.toUriString(), org.springframework.http.HttpMethod.GET, entity, String.class);
        return ResponseEntity.ok(response.getBody());
    }
}
