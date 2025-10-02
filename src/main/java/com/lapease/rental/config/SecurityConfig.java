package com.lapease.rental.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity // Enables Spring Security configuration
public class SecurityConfig {

    /**
     * Defines the PasswordEncoder bean (BCrypt) for hashing.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    /**
     * Configures the security filter chain to permit all requests.
     * This bypasses the default Spring Security login page.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authorize -> authorize
                .anyRequest().permitAll() // Permit access to ALL paths (/, /signup, /admin/*, etc.)
            )
            .csrf(csrf -> csrf.disable()); // Temporarily disable CSRF for simpler form handling
            
        return http.build();
    }
}