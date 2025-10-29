package com.example.inventory.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AuthController {
    private final InMemoryUserDetailsManager inMemoryUserDetailsManager;

    public AuthController(InMemoryUserDetailsManager inMemoryUserDetailsManager) {
        this.inMemoryUserDetailsManager = inMemoryUserDetailsManager;
    }

    @PostMapping("/api/auth/signup")
    public ResponseEntity<?> signup(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "username and password required"));
        }
        if (inMemoryUserDetailsManager.userExists(username)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "user already exists"));
        }
        // NOTE: using withDefaultPasswordEncoder() only for demo / dev purposes
        UserDetails user = User.withDefaultPasswordEncoder()
                .username(username)
                .password(password)
                .roles("USER")
                .build();
        inMemoryUserDetailsManager.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("username", username));
    }
}
