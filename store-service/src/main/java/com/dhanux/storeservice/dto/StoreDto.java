package com.dhanux.storeservice.dto;

import com.dhanux.storeservice.status.StoreStatus;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 2026-01-21 00.21
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
public class StoreDto {
    private String id;
    private String brand;
    private Long storeAdmin;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String description;
    private String storeType;
    private StoreStatus storeStates;
    private StoreContact storeContact;
}
