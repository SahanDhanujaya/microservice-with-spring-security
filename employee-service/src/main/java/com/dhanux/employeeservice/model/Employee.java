package com.dhanux.employeeservice.model;

import com.dhanux.employeeservice.domain.UserRole;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 21:22
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
@Document(collection = "employees")
public class Employee {
    @Id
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
