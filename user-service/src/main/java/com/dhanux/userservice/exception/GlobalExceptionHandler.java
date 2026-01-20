package com.dhanux.userservice.exception;

import com.dhanux.userservice.response.UserResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserException.class)
    public UserResponse<Object> handleUserException(UserException ex) {
        return new UserResponse<>(ex.getMessage(), null, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RuntimeException.class)
    public UserResponse<Object> handleRuntimeException(RuntimeException ex) {
        return new UserResponse<>(ex.getMessage(), null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}