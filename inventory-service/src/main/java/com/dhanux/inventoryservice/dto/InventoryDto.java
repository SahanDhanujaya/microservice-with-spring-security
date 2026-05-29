package com.dhanux.inventoryservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 19:12
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
public class InventoryDto {
    private String id;
    private String name;
    private String productId;
    private Integer quantity;
    private String branchId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
