package com.dhanux.inventoryservice.exception;

import com.dhanux.inventoryservice.dto.InventoryDto;
import com.dhanux.inventoryservice.response.InventoryResponse;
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
    @ExceptionHandler(InventoryException.class)
    public InventoryResponse<InventoryDto> handleStoreException(InventoryException ex) {
        return new InventoryResponse<>(ex.getMessage(), null, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(RuntimeException.class)
    public InventoryResponse<InventoryDto> handleRuntimeException(RuntimeException ex) {
        return new InventoryResponse<>(ex.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}

