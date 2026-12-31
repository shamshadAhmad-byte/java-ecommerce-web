package com.example.java_ecommerce.dto;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;

import lombok.Data;

@Data
public class HttpRequest {
    private HttpMethod method;
    private String uri;
    private HttpHeaders headers;
    private Object body;
}
