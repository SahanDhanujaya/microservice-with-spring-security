package com.dhanux.orderservice.exception;

import com.dhanux.orderservice.dto.OrderDto;
import com.dhanux.orderservice.response.OrderResponse;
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
    @ExceptionHandler(OrderException.class)
    public OrderResponse<OrderDto> handleStoreException(OrderException ex) {
        return new OrderResponse<>(ex.getMessage(), null, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(RuntimeException.class)
    public OrderResponse<OrderDto> handleRuntimeException(RuntimeException ex) {
        return new OrderResponse<>(ex.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}

