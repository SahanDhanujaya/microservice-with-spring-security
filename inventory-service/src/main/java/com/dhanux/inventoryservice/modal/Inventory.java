package com.dhanux.inventoryservice.modal;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 19:16
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
@Document(collection = "inventory")
public class Inventory {
    @Id
    private String id;
    private String name;
    private String productId;
    private Integer quantity;
    private String branchId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
