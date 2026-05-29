package com.dhanux.productservice.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 15:37
 * @ProjectDetails microservice-with-spring-security-1
 */

@Data
@Document(collection = "products")
public class Product {
    @Id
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
