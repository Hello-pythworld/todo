package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/swagger-ui/**",
                    "/v3/api-docs/**"
                ).permitAll()            // ← Swagger는 로그인 없이 접근 허용
                .anyRequest().authenticated()  // ← 나머지는 로그인 필요
            )
            .formLogin(form -> form
                .defaultSuccessUrl("/api/todos", true)  // ← 로그인 성공시 이동
            );
        return http.build();
    }
}