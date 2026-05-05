package com.camara.exchangerateproxy.Service;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ElasticsearchService {

    private final RestTemplate restTemplate = new RestTemplate();

    public void save(String json) {

        String url = "http://localhost:9200/exchange-rate/_doc";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(json, headers);

        restTemplate.postForObject(url, entity, String.class);
    }
}