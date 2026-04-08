package com.example.demo;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
@Order(1)
public class RequestMonitoringFilter extends OncePerRequestFilter {

    private final MonitoringService monitoringService;

    public RequestMonitoringFilter(MonitoringService monitoringService) {
        this.monitoringService = monitoringService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String endpoint = request.getRequestURI();
        String ip = request.getRemoteAddr();
        monitoringService.register(endpoint, ip);
        filterChain.doFilter(request, response);
    }
}

