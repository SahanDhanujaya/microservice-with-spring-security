package com.dhanux.categoryservice.exception;

import com.dhanux.categoryservice.dto.CategoryDto;
import com.dhanux.categoryservice.response.CategoryResponse;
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
    @ExceptionHandler(CategoryException.class)
    public CategoryResponse<CategoryDto> handleStoreException(CategoryException ex) {
        return new CategoryResponse<>(ex.getMessage(), null, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(RuntimeException.class)
    public CategoryResponse<Object> handleRuntimeException(RuntimeException ex) {
        return new CategoryResponse<>(ex.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}

