package com.dhanux.customerservice.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 23:28
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerResponse<T> {
    private String message;
    private T data;
    private HttpStatus statusCode;

}
