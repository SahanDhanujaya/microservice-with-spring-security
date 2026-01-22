package com.dhanux.storeservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 13:44
 * @ProjectDetails microservice-with-spring-security-1
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {
    private String id;
    private String name;
    private String role;
    private String storeId;
    private EmployeeContact contact;
}
