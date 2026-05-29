package com.dhanux.storeservice.exception;

import com.dhanux.storeservice.response.StoreResponse;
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
    @ExceptionHandler(StoreException.class)
    public StoreResponse<Object> handleStoreException(StoreException ex) {
        return new StoreResponse<>(ex.getMessage(), null, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(RuntimeException.class)
    public StoreResponse<Object> handleRuntimeException(RuntimeException ex) {
        return new StoreResponse<>(ex.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}

