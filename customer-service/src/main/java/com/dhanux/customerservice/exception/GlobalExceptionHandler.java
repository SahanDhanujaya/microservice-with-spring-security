package com.dhanux.customerservice.exception;

import com.dhanux.customerservice.dto.CustomerDto;
import com.dhanux.customerservice.exception.CustomerException;
import com.dhanux.customerservice.response.CustomerResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 2026-01-21 12.11
 * @ProjectDetails microservice-with-spring-security-1
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(CustomerException.class)
    public CustomerResponse<CustomerDto> handleStoreException(CustomerException ex) {
        return new CustomerResponse<>(ex.getMessage(), null, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(RuntimeException.class)
    public CustomerResponse<CustomerDto> handleRuntimeException(RuntimeException ex) {
        return new CustomerResponse<>(ex.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}

