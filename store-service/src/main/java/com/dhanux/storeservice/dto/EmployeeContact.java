package com.dhanux.storeservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 13:48
 * @ProjectDetails microservice-with-spring-security-1
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeContact {
    private String email;
    private String phone;
    private String address;
}
