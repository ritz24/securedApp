package com.example.crud.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
    httpSecurity.authorizeHttpRequests(authorize -> authorize
           // Allows public access to the root URL
            .requestMatchers("/users").authenticated() // Requires authentication to access "/menu"
            .anyRequest().authenticated() // Requires authentication for any other request
    );
    return httpSecurity.build();
}
}
