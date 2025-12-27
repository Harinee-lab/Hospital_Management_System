package com.example.Hospital_Management_System.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                // REST API: no CSRF, no HTTP session
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth
                        // ADMIN ONLY
                        .requestMatchers("/api/v1/dashboard/**").hasRole("ADMIN")

                        // DOCTOR + ADMIN: Create appointments
                        .requestMatchers(HttpMethod.POST,
                                "/api/v1/appointments",
                                "/api/v1/appointments/").hasAnyRole("ADMIN", "DOCTOR")

                        // DOCTOR + PATIENT + ADMIN: search + view
                        .requestMatchers(HttpMethod.GET,
                                "/api/v1/appointments/search").hasAnyRole("ADMIN", "DOCTOR", "PATIENT")
                        .requestMatchers(HttpMethod.GET,
                                "/api/v1/appointments/**").hasAnyRole("ADMIN", "DOCTOR", "PATIENT")

                        // ADMIN: Delete + Update
                        .requestMatchers(HttpMethod.DELETE,
                                "/api/v1/appointments/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT,
                                "/api/v1/appointments/**").hasRole("ADMIN")

                        // Everything else must be authenticated
                        .anyRequest().authenticated()
                )

                // For now: Basic Auth (username/password in Postman)
                .httpBasic();

        return http.build();
    }

    // BCrypt password encoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // In-memory users with encoded passwords
    @Bean
    public InMemoryUserDetailsManager userDetailsService(PasswordEncoder encoder) {
        return new InMemoryUserDetailsManager(
                User.withUsername("admin")
                        .password(encoder.encode("admin123"))
                        .roles("ADMIN")
                        .build(),

                User.withUsername("doctor")
                        .password(encoder.encode("doctor123"))
                        .roles("DOCTOR")
                        .build(),

                User.withUsername("patient")
                        .password(encoder.encode("patient123"))
                        .roles("PATIENT")
                        .build()
        );
    }
}
