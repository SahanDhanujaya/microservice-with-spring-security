package com.dhanux.branchservice.exception;

import com.dhanux.branchservice.dto.BranchDto;
import com.dhanux.branchservice.response.BranchResponse;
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
    @ExceptionHandler(BranchException.class)
    public BranchResponse<BranchDto> handleStoreException(BranchException ex) {
        return new BranchResponse<>(ex.getMessage(), null, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(RuntimeException.class)
    public BranchResponse<BranchDto> handleRuntimeException(RuntimeException ex) {
        return new BranchResponse<>(ex.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}

