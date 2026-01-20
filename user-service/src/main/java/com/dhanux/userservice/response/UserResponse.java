package com.dhanux.userservice.response;

import com.dhanux.userservice.dto.UserDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.util.Objects;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 20/01/2026 01:22
 * @ProjectDetails microservice-with-spring-security
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class  UserResponse <T> {
    private String message;
    private T user;
    private HttpStatus status;
}
