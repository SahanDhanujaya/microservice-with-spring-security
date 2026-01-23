package com.dhanux.inventoryservice.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 19:10
 * @ProjectDetails microservice-with-spring-security-1
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryResponse<T> {
    private String message;
    private T data;
    private HttpStatus statusCode;
}
