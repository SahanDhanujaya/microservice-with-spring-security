package com.dhanux.authservice.response;

import com.dhanux.authservice.dto.UserDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 20/01/2026 01:22
 * @ProjectDetails microservice-with-spring-security
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String message;
    private UserDto user;
    private HttpStatus status;
}
