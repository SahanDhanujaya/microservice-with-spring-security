package com.dhanux.authservice.controller;

import com.dhanux.authservice.dto.LoginDto;
import com.dhanux.authservice.dto.UserDto;
import com.dhanux.authservice.exception.UserException;
import com.dhanux.authservice.response.AuthResponse;
import com.dhanux.authservice.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.logging.Logger;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 19/01/2026 23:26
 * @ProjectDetails microservice-with-spring-security
 */

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginDto user) {
        try {
            AuthResponse response = authService.login(user);
            if (response.getUser() == null) {
                return new AuthResponse(null, "Login Failed: Invalid credentials", null, HttpStatus.NOT_FOUND);
            }
            return response;
        } catch (UserException e) {
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/signup")
    public AuthResponse signup(@RequestBody UserDto user) {
        try {
            return authService.signup(user);
        } catch (UserException e) {
            throw new RuntimeException(e);
        }
    }

}
