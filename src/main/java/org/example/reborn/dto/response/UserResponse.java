package org.example.reborn.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.reborn.entity.User;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private Long id;
    private String username;
    private String email;
    private String characterName;
    private User.WowClass wowClass;
    private User.Specialization specialization;
    private User.Role role;
    private Integer points;
    private User.UserRole userRole;
    private Boolean isActive;
    private LocalDateTime createdAt;
}
