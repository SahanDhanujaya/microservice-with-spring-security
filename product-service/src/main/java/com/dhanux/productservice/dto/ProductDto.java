package com.dhanux.productservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 15:43
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
public class ProductDto {
    private String id;
    private String name;
    private String sku;
    private String description;
    private double mrp;
    private double sellingPrice;
    private String brand;
    private String categoryId;
    private String storeId;
    private String imageUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
