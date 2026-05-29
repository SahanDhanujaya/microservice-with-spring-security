package com.dhanux.productservice.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 2026-01-21 11.59
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponse<T> {
    private String message;
    private T store;
    private HttpStatus status;
}
