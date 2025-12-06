package org.example.reborn.service;

import lombok.RequiredArgsConstructor;
import org.example.reborn.dto.request.LoginRequest;
import org.example.reborn.dto.request.RegisterRequest;
import org.example.reborn.dto.response.AuthResponse;
import org.example.reborn.dto.response.UserResponse;
import org.example.reborn.entity.User;
import org.example.reborn.repository.UserRepository;
import org.example.reborn.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        // Create the user
        UserResponse userResponse = userService.createUser(request);

        // Generate token
        String token = jwtUtil.generateToken(request.getUsername());

        return new AuthResponse(token, userResponse);
    }

    public AuthResponse login(LoginRequest request) {
        // Authenticate the user
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );


        // If authentication successful, get user details
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // Generate token
        String token = jwtUtil.generateToken(user.getUsername());

        // Map user to response
        UserResponse userResponse = userService.getUserByUsername(user.getUsername());

        return new AuthResponse(token, userResponse);
    }
}
