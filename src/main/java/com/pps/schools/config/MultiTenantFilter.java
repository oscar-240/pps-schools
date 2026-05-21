package com.pps.schools.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class MultiTenantFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String tenantHeader = request.getHeader("X-School-ID");

        if (tenantHeader != null && !tenantHeader.isBlank()) {
            try {
                Long schoolId = Long.parseLong(tenantHeader);
                TenantContext.setCurrentTenant(schoolId);
            } catch (Exception e) {
                // Invalid tenant ID - ignore
            }
        }

        try {
            filterChain.doFilter(request, response);
        } finally {
            TenantContext.clear(); // Clean up
        }
    }
}