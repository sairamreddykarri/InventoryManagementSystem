package com.example.inventory.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;

@Configuration
public class SecurityConfig {

    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("password")
                .roles("ADMIN", "USER")
                .build();
        UserDetails user = User.withDefaultPasswordEncoder()
                .username("user")
                .password("password")
                .roles("USER")
                .build();
        return new InMemoryUserDetailsManager(admin, user);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            // Return a minimal JSON 401 response without the WWW-Authenticate header
            .exceptionHandling(eh -> eh.authenticationEntryPoint((request, response, authException) -> {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json;charset=UTF-8");
                try {
                    response.getWriter().write("{\"error\":\"Unauthorized\"}");
                } catch (IOException ex) {
                    // ignore write errors
                }
            }))
            .authorizeHttpRequests(auth -> auth
                // Permit common static resource locations (css/js/images/favicon) to avoid browser auth popups
                .requestMatchers(PathRequest.toStaticResources().atCommonLocations()).permitAll()
                // H2 console servlet is registered separately; use Ant-style matcher to avoid ambiguity
                .requestMatchers(new AntPathRequestMatcher("/h2-console/**")).permitAll()
                // Allow index, root, favicon and signup
                .requestMatchers(new AntPathRequestMatcher("/"), new AntPathRequestMatcher("/index.html"), new AntPathRequestMatcher("/favicon.ico"), new AntPathRequestMatcher("/api/auth/signup")).permitAll()
                // API endpoints
                .requestMatchers(new AntPathRequestMatcher("/api/products/**")).hasAnyRole("USER", "ADMIN")
                .requestMatchers(new AntPathRequestMatcher("/api/audit")).hasAnyRole("USER", "ADMIN")
                .anyRequest().authenticated()
            )
            .httpBasic(httpb -> httpb.authenticationEntryPoint((request, response, authException) -> {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json;charset=UTF-8");
                try { response.getWriter().write("{\"error\":\"Unauthorized\"}"); } catch (IOException ex) { }
            }));

        // allow frames for H2 console
        http.headers().frameOptions().sameOrigin();
        return http.build();
    }
}
