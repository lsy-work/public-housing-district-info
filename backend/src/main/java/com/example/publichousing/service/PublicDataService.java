package com.example.publichousing.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class PublicDataService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${public-data.api.url:https://api.example.com/public-housing}")
    private String apiUrl;

    @Value("${public-data.api.key:YOUR_API_KEY}")
    private String apiKey;

    public String fetchDistrictData(int page, int size) {
        String url = UriComponentsBuilder.fromHttpUrl(apiUrl)
                .queryParam("serviceKey", apiKey)
                .queryParam("pageNo", page)
                .queryParam("numOfRows", size)
                .toUriString();

        return restTemplate.getForObject(url, String.class);
    }
}
