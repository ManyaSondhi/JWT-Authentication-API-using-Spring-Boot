package com.AIML._A.JWT_Auth.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable()) // VERY IMPORTANT
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/login").permitAll() // allow login
                .anyRequest().permitAll() // allow all (for now)
            );

        return http.build();
    }
}

