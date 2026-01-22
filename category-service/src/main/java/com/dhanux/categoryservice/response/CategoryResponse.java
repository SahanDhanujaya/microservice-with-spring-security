package com.dhanux.categoryservice.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 20:01
 * @ProjectDetails microservice-with-spring-security-1
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponse<T> {
    private String message;
    private T data;
    private HttpStatus status;
}
