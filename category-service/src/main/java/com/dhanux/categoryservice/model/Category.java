package com.dhanux.categoryservice.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 20:06
 * @ProjectDetails microservice-with-spring-security-1
 */

@Data
@Document(collection = "categories")
public class Category {
    @Id
    private String id;
    private String name;
    private String[] productIds;
    private String[] storeIds;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
