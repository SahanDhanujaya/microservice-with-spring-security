package com.dhanux.shiftreportservice.exception;

import com.dhanux.shiftreportservice.dto.ShiftReportDto;
import com.dhanux.shiftreportservice.response.ShiftReportResponse;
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
    @ExceptionHandler(ShiftReportException.class)
    public ShiftReportResponse<ShiftReportDto> handleStoreException(ShiftReportException ex) {
        return new ShiftReportResponse<>(ex.getMessage(), null, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(RuntimeException.class)
    public ShiftReportResponse<ShiftReportDto> handleRuntimeException(RuntimeException ex) {
        return new ShiftReportResponse<>(ex.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}

