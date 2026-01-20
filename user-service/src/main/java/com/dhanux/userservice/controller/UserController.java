package com.dhanux.userservice.controller;

import com.dhanux.userservice.dto.UserDto;
import com.dhanux.userservice.exception.UserException;
import com.dhanux.userservice.response.UserResponse;
import com.dhanux.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 20/01/2026 02:55
 * @ProjectDetails microservice-with-spring-security
 */
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/all")
    public UserResponse<List<UserDto>> getAllUsers() {
        try {
            List<UserDto> allUsers = userService.getAllUsers();
            if (allUsers.isEmpty()) {
                return new UserResponse<>("No users found", allUsers, HttpStatus.NOT_FOUND);
            }
            return new UserResponse<>("Users retrieved successfully", allUsers, HttpStatus.OK);
        } catch (UserException e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/by-email/{email}")
    public UserResponse<UserDto> getUserByEmail(@PathVariable String email) {
        try {
            UserDto userByEmail = userService.getUserByEmail(email.trim());
            return new UserResponse<>("User retrieved successfully", userByEmail, HttpStatus.OK);
        } catch (UserException e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/by-id/{id}")
    public UserResponse<UserDto> getUserById(@PathVariable Long id) {
        try {
            UserDto userById = userService.getUserById(id);
            return new UserResponse<>("User retrieved successfully", userById, HttpStatus.OK);
        } catch (UserException e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/current")
    public UserResponse<UserDto> getCurrentUser() {
        try {
            UserDto currentUser = userService.getCurrentUser();
            return new UserResponse<>("Current user retrieved successfully", currentUser, HttpStatus.OK);
        } catch (UserException e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/token")
    public UserResponse<UserDto> getUserFromJwtToken(@RequestHeader("Authorization") String authorizationHeader) {
        try {
            UserDto userFromToken = userService.getUserFromJwtToken(authorizationHeader);
            return new UserResponse<>("User retrieved from token successfully", userFromToken, HttpStatus.OK);
        } catch (UserException e) {
            throw new RuntimeException(e);
        }
    }
}
