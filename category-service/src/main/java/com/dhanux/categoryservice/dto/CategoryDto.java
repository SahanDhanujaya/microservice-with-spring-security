package com.dhanux.categoryservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 20:02
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
public class CategoryDto {
    private String id;
    private String name;
    private String[] productIds;
    private String[] storeIds;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
