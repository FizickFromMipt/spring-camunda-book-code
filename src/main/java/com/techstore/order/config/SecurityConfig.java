package com.techstore.order.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        // Глава 15.2:
        // 1. отключить csrf, настроить authorizeHttpRequests
        // 2. задать requestMatchers с ролями для эндпоинтов
        // 3. включить httpBasic и frameOptions sameOrigin
        return null;
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        // Глава 15.2:
        // 1. создать пользователей admin, manager1, operator1 через User.builder()
        // 2. назначить роли
        // 3. вернуть InMemoryUserDetailsManager
        return null;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Глава 15.2: вернуть BCryptPasswordEncoder
        return null;
    }
}
