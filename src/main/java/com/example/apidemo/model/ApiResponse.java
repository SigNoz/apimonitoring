package com.example.apidemo.model;

import org.springframework.http.ResponseEntity;

public class ApiResponse {
    private int statusCode;
    private String body;
    private String error;

    public ApiResponse(int statusCode, String body, String error) {
        this.statusCode = statusCode;
        this.body = body;
        this.error = error;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getBody() {
        return body;
    }

    public String getError() {
        return error;
    }

    public ResponseEntity<String> getResponse() {
        if (error != null) {
            return ResponseEntity.status(statusCode).body(error);
        }
        return ResponseEntity.status(statusCode).body(body);
    }
} 