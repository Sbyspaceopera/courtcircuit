package org.example.courtcircuit.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfiguration {
    public static final String LOGIN_PAGE_URL = "/login";

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        // Allow the default CSRF configuration
        http.csrf(Customizer.withDefaults());

        // Configure the filter chain to allow requests to the provided endpoints
        http
                .authorizeHttpRequests(
                        (httpRequest) -> {
                            httpRequest
                                    // Only for logged-in clients
                                    .requestMatchers("/order/**", "/payment/**", "/account/**")
                                    .authenticated()
                                    // Everything else is public
                                    .anyRequest()
                                    .permitAll();
                        }
                );

        // Use custom login page
        http.formLogin(form -> form.loginPage(LOGIN_PAGE_URL).permitAll());

        return http.build();
    }
}
