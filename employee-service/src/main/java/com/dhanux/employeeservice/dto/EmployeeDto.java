package com.dhanux.employeeservice.dto;

import com.dhanux.employeeservice.domain.UserRole;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 21:23
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
public class EmployeeDto {
    private String id;
    private String fullName;
    private String email;
    private String phone;
    private UserRole role;
    private String password;
    private String branchId;
    private String storeId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastLogin;
}
