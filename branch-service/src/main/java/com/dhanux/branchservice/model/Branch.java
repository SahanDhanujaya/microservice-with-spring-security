package com.dhanux.branchservice.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 01:19
 * @ProjectDetails microservice-with-spring-security-1
 */

@Data
@Document(collection = "branches")
public class Branch {
    @Id
    private String id;
    private String name;
    private String address;
    private String phoneNumber;
    private String email;
    private List<String> workingDays;
    private LocalTime openingTime;
    private LocalTime closingTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String storeId;
    private String managerId;
}
