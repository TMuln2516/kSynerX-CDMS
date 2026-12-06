package com.example.CDMS.controller;

import com.example.CDMS.dto.request.ProductRequest;
import com.example.CDMS.service.ProductService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/webhooks/products")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ProductWebhookController {
    ProductService productService;

    @PostMapping("/")
    public ResponseEntity<Void> receiveProductWebhook(
            @RequestBody ProductRequest request) {
        productService.syncProduct(request);
        return ResponseEntity.ok().build();
    }
}
