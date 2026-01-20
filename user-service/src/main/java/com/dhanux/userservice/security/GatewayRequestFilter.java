package com.dhanux.userservice.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class GatewayRequestFilter extends OncePerRequestFilter {

    private static final String GATEWAY_HEADER = "X-GATEWAY-KEY";
    private static final String GATEWAY_SECRET = "gateway-secret-123";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String gatewayKey = request.getHeader(GATEWAY_HEADER);
        if (!GATEWAY_SECRET.equals(gatewayKey)) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        filterChain.doFilter(request, response);
    }
}
