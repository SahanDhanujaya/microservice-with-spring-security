package com.dhanux.storeservice.dto;

import lombok.Data;
import org.springframework.context.annotation.Bean;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 2026-01-21 10.44
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
public class StoreContact {
    private String email;
    private String phoneNumber;
    private String address;
}
