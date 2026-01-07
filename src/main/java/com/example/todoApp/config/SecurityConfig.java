package com.example.todoApp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 🔓 Disattiva CSRF per permettere test da Postman o frontend
                .csrf().disable()

                // 🔑 Autorizza tutte le richieste solo dopo autenticazione base
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login", "/images/**", "/api/**").permitAll() // Login pubblico
                        .anyRequest().authenticated() // Tutto i resto richiede login
                )
                .formLogin(form -> form
                        .loginPage("/login") // Pagina di Login personalizzata
                        .loginProcessingUrl("/perform_login") // Endpoint Post del form
                        .defaultSuccessUrl("/tasks", true) // Dopo il login vai qui
                        .failureUrl("/login?error=true") // Se fallisce, torna qui
                        .permitAll()

                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout=true")
                        .permitAll()
                );
                return http.build();


    }
}
