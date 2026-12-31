package com.example.java_ecommerce.service.client;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.java_ecommerce.dto.HttpRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HTTPServiceEngine {
    private final RestClient restClient;

    public void makeHttpCall(HttpRequest request) {
        try {
            
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while sending HTTP request", e);
        }
    }

}
