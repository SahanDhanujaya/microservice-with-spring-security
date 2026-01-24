package com.dhanux.shiftreportservice.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 00:13
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShiftReportResponse<T> {
    private String message;
    private T data;
    private HttpStatus statusCode;
}
