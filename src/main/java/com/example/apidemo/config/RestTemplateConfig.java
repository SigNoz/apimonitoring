package com.example.apidemo.config;

import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.StatusCode;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();
        List<ClientHttpRequestInterceptor> interceptors = new ArrayList<>();
        interceptors.add(new OpenTelemetryClientHttpRequestInterceptor());
        restTemplate.setInterceptors(interceptors);
        return restTemplate;
    }

    private static class OpenTelemetryClientHttpRequestInterceptor implements ClientHttpRequestInterceptor {
        @Override
        public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution) throws IOException {
            Span span = Span.current();
            if (span != null) {
                span.setAttribute("http.request.method", request.getMethod().name());
                span.setAttribute("http.url", request.getURI().toString());
                span.setAttribute("url.full", request.getURI().toString());
                span.setAttribute("server.address", request.getURI().getHost());
                span.setAttribute("net.peer.name", request.getURI().getHost());
                span.setAttribute("http.request.headers", request.getHeaders().toString());
                if (body != null && body.length > 0) {
                    span.setAttribute("http.request.body", new String(body, StandardCharsets.UTF_8));
                }
            }

            try {
                ClientHttpResponse response = execution.execute(request, body);
                if (span != null) {
                    int statusCode = response.getStatusCode().value();
                    String statusText = response.getStatusText();
                    
                    span.setAttribute("http.response.status_code", String.valueOf(statusCode));
                    span.setAttribute("http.response.status_text", statusText);
                    span.setAttribute("http.response.headers", response.getHeaders().toString());
                    
                    if (statusCode >= 400) {
                        // Read response body for error details
                        String responseBody = "";
                        try (BufferedReader reader = new BufferedReader(new InputStreamReader(response.getBody(), StandardCharsets.UTF_8))) {
                            responseBody = reader.lines().collect(Collectors.joining("\n"));
                        }
                        
                        String errorMessage;
                        if (statusCode >= 500) {
                            errorMessage = String.format("Server Error: HTTP %d %s - %s", statusCode, statusText, responseBody);
                        } else if (statusCode == 429) {
                            errorMessage = String.format("Rate Limited: HTTP %d %s - %s", statusCode, statusText, responseBody);
                        } else if (statusCode == 403) {
                            errorMessage = String.format("Forbidden: HTTP %d %s - %s", statusCode, statusText, responseBody);
                        } else if (statusCode == 401) {
                            errorMessage = String.format("Unauthorized: HTTP %d %s - %s", statusCode, statusText, responseBody);
                        } else {
                            errorMessage = String.format("Client Error: HTTP %d %s - %s", statusCode, statusText, responseBody);
                        }
                        
                        span.setStatus(StatusCode.ERROR, errorMessage);
                        span.setAttribute("error.type", String.valueOf(statusCode));
                        span.setAttribute("error.message", responseBody);
                        span.recordException(new RuntimeException(errorMessage));
                    } else {
                        String successMessage = String.format("HTTP %d %s", statusCode, statusText);
                        span.setStatus(StatusCode.OK, successMessage);
                    }
                }
                return response;
            } catch (HttpClientErrorException e) {
                if (span != null) {
                    String errorMessage = String.format("Client Error: HTTP %d %s - %s", 
                        e.getStatusCode().value(), e.getStatusText(), e.getResponseBodyAsString());
                    RuntimeException error = new RuntimeException(errorMessage);
                    span.recordException(error);
                    span.setStatus(StatusCode.ERROR, error.getMessage());
                    span.setAttribute("error.type", "HTTP_CLIENT_ERROR");
                    span.setAttribute("error.message", e.getResponseBodyAsString());
                }
                throw e;
            } catch (HttpServerErrorException e) {
                if (span != null) {
                    String errorMessage = String.format("Server Error: HTTP %d %s - %s", 
                        e.getStatusCode().value(), e.getStatusText(), e.getResponseBodyAsString());
                    RuntimeException error = new RuntimeException(errorMessage);
                    span.recordException(error);
                    span.setStatus(StatusCode.ERROR, error.getMessage());
                    span.setAttribute("error.type", "HTTP_SERVER_ERROR");
                    span.setAttribute("error.message", e.getResponseBodyAsString());
                }
                throw e;
            } catch (ResourceAccessException e) {
                if (span != null) {
                    String errorMessage;
                    if (e.getCause() instanceof SocketTimeoutException) {
                        errorMessage = "Request Timeout: " + e.getMessage();
                        span.setAttribute("error.type", "TIMEOUT");
                    } else if (e.getCause() instanceof ConnectException) {
                        errorMessage = "Connection Failed: " + e.getMessage();
                        span.setAttribute("error.type", "CONNECTION_FAILED");
                    } else if (e.getCause() instanceof UnknownHostException) {
                        errorMessage = "Unknown Host: " + e.getMessage();
                        span.setAttribute("error.type", "UNKNOWN_HOST");
                    } else {
                        errorMessage = "Resource Access Error: " + e.getMessage();
                        span.setAttribute("error.type", "RESOURCE_ACCESS_ERROR");
                    }
                    RuntimeException error = new RuntimeException(errorMessage);
                    span.recordException(error);
                    span.setStatus(StatusCode.ERROR, error.getMessage());
                    span.setAttribute("error.message", e.getMessage());
                }
                throw e;
            } catch (IOException e) {
                if (span != null) {
                    String errorMessage = "IO Error: " + e.getMessage();
                    RuntimeException error = new RuntimeException(errorMessage);
                    span.recordException(error);
                    span.setStatus(StatusCode.ERROR, error.getMessage());
                    span.setAttribute("error.type", "IO_EXCEPTION");
                    span.setAttribute("error.message", e.getMessage());
                }
                throw e;
            }
        }
    }
} 