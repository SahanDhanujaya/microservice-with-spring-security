package com.dhanux.authservice.service;

import com.dhanux.authservice.dto.LoginDto;
import com.dhanux.authservice.dto.UserDto;
import com.dhanux.authservice.exception.UserException;
import com.dhanux.authservice.response.AuthResponse;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 20/01/2026 01:16
 * @ProjectDetails microservice-with-spring-security
 */
public interface AuthService {
    AuthResponse signup(UserDto user) throws UserException;
    AuthResponse login(LoginDto login) throws UserException;
}
