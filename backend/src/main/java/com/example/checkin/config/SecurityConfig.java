package com.example.checkin.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable() // Disable CSRF for development/simplicity as we might use JWT or simple REST
            .cors().and()     // Enable CORS
            .authorizeRequests()
            .antMatchers("/api/**").permitAll() // Let JwtInterceptor handle auth
            .anyRequest().permitAll()
            .and()
            .httpBasic().disable() // Disable Basic Auth
            .formLogin().disable(); // Disable Form Login

        return http.build();
    }
}
