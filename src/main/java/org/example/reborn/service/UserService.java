package org.example.reborn.service;

import lombok.RequiredArgsConstructor;
import org.example.reborn.dto.request.RegisterRequest;
import org.example.reborn.dto.response.LeaderboardResponse;
import org.example.reborn.dto.response.UserResponse;
import org.example.reborn.entity.User;
import org.example.reborn.repository.RaidAttendanceRepository;
import org.example.reborn.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RaidAttendanceRepository raidAttendanceRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse createUser(RegisterRequest request) {
        // Check if username already exists
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setCharacterName(request.getCharacterName());
        user.setWowClass(request.getWowClass());
        user.setSpecialization(request.getSpecialization());
        user.setRole(request.getRole());
        user.setPoints(0);
        user.setUserRole(User.UserRole.MEMBER);
        user.setIsActive(true);

        User savedUser = userRepository.save(user);
        return mapToUserResponse(savedUser);
    }

    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToUserResponse(user);
    }

    public UserResponse getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToUserResponse(user);
    }

    public List<UserResponse> getAllActiveUsers() {
        return userRepository.findByIsActiveTrue()
                .stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());
    }

    public List<UserResponse> getUsersByClass(User.WowClass wowClass) {
        return userRepository.findByWowClass(wowClass)
                .stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());
    }

    public List<UserResponse> getUsersByRole(User.Role role) {
        return userRepository.findByRole(role)
                .stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());
    }

    public List<LeaderboardResponse> getLeaderboard() {
        List<User> users = userRepository.findAllByOrderByPointsDesc();

        return users.stream()
                .map((user) -> {
                    long raidsAttended = raidAttendanceRepository.countByUserAndWasPresentTrue(user);
                    LeaderboardResponse response = new LeaderboardResponse();
                    response.setUserId(user.getId());
                    response.setCharacterName(user.getCharacterName());
                    response.setWowClass(user.getWowClass());
                    response.setSpecialization(user.getSpecialization());
                    response.setRole(user.getRole());
                    response.setPoints(user.getPoints());
                    response.setRaidsAttended((int) raidsAttended);
                    return response;
                })
                .collect(Collectors.toList());
    }

    @Transactional
    public UserResponse updateUser(Long id, RegisterRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setEmail(request.getEmail());
        user.setCharacterName(request.getCharacterName());
        user.setWowClass(request.getWowClass());
        user.setSpecialization(request.getSpecialization());
        user.setRole(request.getRole());

        User updatedUser = userRepository.save(user);
        return mapToUserResponse(updatedUser);
    }

    @Transactional
    public void deactivateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setIsActive(false);
        userRepository.save(user);
    }

    // Helper method to map User entity to UserResponse DTO
    private UserResponse mapToUserResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setCharacterName(user.getCharacterName());
        response.setWowClass(user.getWowClass());
        response.setSpecialization(user.getSpecialization());
        response.setRole(user.getRole());
        response.setPoints(user.getPoints());
        response.setUserRole(user.getUserRole());
        response.setIsActive(user.getIsActive());
        response.setCreatedAt(user.getCreatedAt());
        return response;
    }
}
