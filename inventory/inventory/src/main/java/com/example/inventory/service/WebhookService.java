package com.example.inventory.service;

import com.example.inventory.dto.respone.CreateProductResponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class WebhookService {

    final RestTemplate restTemplate;

    @Value("${cdms.webhook.url}")
    String webhookUrl;

    public void sendProductWebhook(CreateProductResponse product) {
        restTemplate.postForEntity(
                webhookUrl,
                product,
                String.class
        );
    }
}
