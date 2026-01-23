package com.dhanux.employeeservice.exception;

import com.dhanux.employeeservice.dto.EmployeeDto;
import com.dhanux.employeeservice.response.EmployeeResponse;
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
    @ExceptionHandler(EmployeeException.class)
    public EmployeeResponse<EmployeeDto> handleStoreException(EmployeeException ex) {
        return new EmployeeResponse<>(ex.getMessage(), null, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(RuntimeException.class)
    public EmployeeResponse<EmployeeDto> handleRuntimeException(RuntimeException ex) {
        return new EmployeeResponse<>(ex.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}

