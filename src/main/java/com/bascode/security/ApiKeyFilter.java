package com.bascode.security;


import java.io.IOException;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class ApiKeyFilter extends OncePerRequestFilter {
	 
    private final ApiKeyAuthenticationManager authManager;
    private final HandlerExceptionResolver resolver;

	public ApiKeyFilter(ApiKeyAuthenticationManager authManager,
			@Qualifier("handlerExceptionResolver") HandlerExceptionResolver resolver) {
		this.authManager = authManager;
		this.resolver = resolver;
	}

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String apiKey = request.getHeader("x-api-key");

        if (apiKey == null) {
            resolver.resolveException(request, response, null, new BadCredentialsException("Missing API Key"));
            return;
        }
        try {
            // 2. Delegate validation to the Manager
            ApiKeyAuthentication authRequest = new ApiKeyAuthentication(apiKey);
            Authentication authResult = authManager.authenticate(authRequest);
            // 3. Set the context so Spring Security knows we are "Logged In"
            SecurityContextHolder.getContext().setAuthentication(authResult);
            
            // 4. Continue the chain and EXIT the method
            filterChain.doFilter(request, response);
        } catch (AuthenticationException e) {
        	resolver.resolveException(request, response, null, e);
        }
    }
    
    
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        return path.startsWith("/api/admin/");
    }

}




