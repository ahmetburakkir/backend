package com.example.backendapi.controller;

import com.example.backendapi.dto.AuthResponse;
import com.example.backendapi.dto.LoginRequest;
import com.example.backendapi.dto.RegisterRequest;
import com.example.backendapi.entity.User;
import com.example.backendapi.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest req) {
        User user = authService.register(req);
        String token = authService.generateToken(user);
        return ResponseEntity.ok(new AuthResponse(token, user));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest req) {
        User user = authService.login(req);
        String token = authService.generateToken(user);
        return ResponseEntity.ok(new AuthResponse(token, user));
    }
}
