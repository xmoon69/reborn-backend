package org.example.reborn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.reborn.dto.request.LoginRequest;
import org.example.reborn.dto.request.RegisterRequest;
import org.example.reborn.dto.response.AuthResponse;
import org.example.reborn.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}
