package com.dhanux.userservice.service;

import java.util.List;

import com.dhanux.userservice.dto.UserDto;
import com.dhanux.userservice.exception.UserException;
import com.dhanux.userservice.modal.User;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 20/01/2026 02:42
 * @ProjectDetails microservice-with-spring-security
 */
public interface UserService {
    UserDto getUserFromJwtToken(String token) throws UserException;
    UserDto getCurrentUser() throws UserException;
    UserDto getUserByEmail(String email) throws UserException;
    UserDto getUserById(Long id) throws UserException;
    List<UserDto> getAllUsers() throws UserException;
}
