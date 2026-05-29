package com.dhanux.customerservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 23:27
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
public class CustomerDto {
    private String id;
    private String name;
    private String email;
    private String phone;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
