package com.userService.UserService.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

//        http
//                // 🚫 Disable CSRF for APIs
//                .csrf(csrf -> csrf.disable())
//
//                // 🔓 Permit some endpoints and secure the rest
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/auth/**", "/public/**").permitAll() // public endpoints
//                        .anyRequest().authenticated() // everything else must be authenticated
//                )
//
//                // 🔐 Use default Spring Security login (form login)
//                .formLogin(Customizer.withDefaults())
//
//                // 🔐 Enable logout
//                .logout(Customizer.withDefaults());

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                        .anyRequest().permitAll() // everything else must be authenticated
                );
        return http.build();
    }
}
