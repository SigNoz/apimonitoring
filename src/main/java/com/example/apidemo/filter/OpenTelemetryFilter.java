package com.example.apidemo.filter;

import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.SpanKind;
import io.opentelemetry.api.trace.StatusCode;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class OpenTelemetryFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        Span span = Span.current();
        if (span != null) {
            try {
                filterChain.doFilter(request, response);
                
                int statusCode = response.getStatus();
                if (statusCode >= 400) {
                    String errorMessage = String.format("HTTP %d", statusCode);
                    span.setStatus(StatusCode.ERROR, errorMessage);
                } else {
                    span.setStatus(StatusCode.OK);
                }
            } catch (Exception e) {
                span.setStatus(StatusCode.ERROR, e.getMessage());
                throw e;
            }
        } else {
            filterChain.doFilter(request, response);
        }
    }
} 