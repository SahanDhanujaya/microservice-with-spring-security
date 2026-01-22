package com.dhanux.storeservice.model;

import com.dhanux.storeservice.dto.StoreContact;
import com.dhanux.storeservice.status.StoreStatus;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.annotation.processing.Generated;
import java.time.LocalDateTime;
import java.util.*;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 2026-01-21 00.19
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
@Document(collection = "stores")
public class Store {
    @Id
    private String id;
    private String brand;
    private Long storeAdmin;
    private List<String> employeeIds = new ArrayList<>();
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String description;
    private String storeType;
    private StoreStatus storeStates;
    private StoreContact storeContact;

}
