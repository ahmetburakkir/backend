package com.example.backendapi.dto;

import com.example.backendapi.entity.User;

public class AuthResponse {
    private String token; // şimdilik dummy
    private User user;

    public AuthResponse(String token, User user) {
        this.token = token;
        this.user = user;
    }

    public String getToken() { return token; }
    public User getUser() { return user; }
}
