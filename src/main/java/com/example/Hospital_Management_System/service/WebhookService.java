package com.example.Hospital_Management_System.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
import java.util.Objects;

@Service
public class WebhookService {
    private final RestTemplate restTemplate;
    public WebhookService(RestTemplate restTemplate){
        this.restTemplate=restTemplate;
    }
    public void sendWebhook(String url, Map<String, Object> payload){
        restTemplate.postForObject(url,payload,String.class);
    }
}
