package com.dhanux.userservice.service.impl;

import com.dhanux.userservice.configuration.JwtProvider;
import com.dhanux.userservice.dto.UserDto;
import com.dhanux.userservice.exception.UserException;
import com.dhanux.userservice.modal.User;
import com.dhanux.userservice.repository.UserRepository;
import com.dhanux.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;

import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 20/01/2026 02:44
 * @ProjectDetails microservice-with-spring-security
 */

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final JwtProvider jwtProvider;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public UserDto getUserFromJwtToken(String token) throws UserException {
        if (token == null || token.isEmpty()) {
            throw new UserException("Invalid JWT token");
        }
        System.out.println("Extracting user from JWT token: " + token);
        String email = jwtProvider.getEmailFromToken(token);
        User existingUser = userRepository.findByEmail(email);
        if (existingUser == null) {
            throw new UserException("User not found with email: " + email);
        }
        return modelMapper.map(existingUser, UserDto.class);
    }

    @Override
    public UserDto getCurrentUser() throws UserException {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        System.out.println("Current user email from SecurityContext: " + email);
        User existingUser = userRepository.findByEmail(email);
        if (existingUser == null) {
            throw new UserException("Current user not found with email: " + email);
        }
        return modelMapper.map(existingUser, UserDto.class);
    }

    @Override
    public UserDto getUserByEmail(String email) throws UserException {
        if (email == null || email.isEmpty()) {
            throw new UserException("Email cannot be null or empty");
        }
        User existingUser = userRepository.findByEmail(email);
        if (existingUser == null) {
            throw new UserException("User not found with email: " + email);
        }
        return modelMapper.map(existingUser, UserDto.class);
    }

    @Override
    public UserDto getUserById(Long id) throws UserException {
        User user = userRepository.findById(id).orElseThrow(
                () -> new UserException("User not found with id: " + id)
        );
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public List<UserDto> getAllUsers() throws UserException {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .toList();
    }
}
