package com.dhanux.userservice.dto;

import com.dhanux.userservice.domain.UserRole;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 20/01/2026 02:40
 * @ProjectDetails microservice-with-spring-security
 */
@Data
public class UserDto {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private UserRole role;
    private String password;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastLogin;
}
