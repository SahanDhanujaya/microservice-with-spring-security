package com.dhanux.authservice.dto;

import lombok.Data;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 20/01/2026 01:19
 * @ProjectDetails microservice-with-spring-security
 */

@Data
public class LoginDto {
    private String email;
    private String password;
}
