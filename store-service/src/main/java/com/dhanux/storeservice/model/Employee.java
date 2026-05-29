package com.dhanux.storeservice.model;

import com.dhanux.storeservice.dto.EmployeeContact;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 13:46
 * @ProjectDetails microservice-with-spring-security-1
 */

@Data
@Document(collection = "employees")
public class Employee {
    @Id
    private String id;
    private String name;
    private String role;
    private String storeId;
    private EmployeeContact contact;
}
