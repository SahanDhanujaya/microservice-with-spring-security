package com.dhanux.refundservice.exception;

import com.dhanux.refundservice.dto.RefundDto;
import com.dhanux.refundservice.response.RefundResponse;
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
    @ExceptionHandler(RefundException.class)
    public RefundResponse<RefundDto> handleStoreException(RefundException ex) {
        return new RefundResponse<>(ex.getMessage(), null, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(RuntimeException.class)
    public RefundResponse<RefundDto> handleRuntimeException(RuntimeException ex) {
        return new RefundResponse<>(ex.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}

