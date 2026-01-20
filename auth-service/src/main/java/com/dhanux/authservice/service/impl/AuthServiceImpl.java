package com.dhanux.authservice.service.impl;

import com.dhanux.authservice.configuration.JwtProvider;
import com.dhanux.authservice.domain.UserRole;
import com.dhanux.authservice.dto.LoginDto;
import com.dhanux.authservice.dto.UserDto;
import com.dhanux.authservice.exception.UserException;
import com.dhanux.authservice.modal.User;
import com.dhanux.authservice.repository.UserRepository;
import com.dhanux.authservice.response.AuthResponse;
import com.dhanux.authservice.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 20/01/2026 01:17
 * @ProjectDetails microservice-with-spring-security
 */
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final JwtProvider jwtProvider;
    private final PasswordEncoder passwordEncoder;
    private final CustomUserImplementation customUserImplementation;

    @Override
    public AuthResponse signup(UserDto user) throws UserException {
        User existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser != null) {
            throw new UserException("User already exists with email: " + user.getEmail());
        }
        if (user.getRole().equals(UserRole.ROLE_ADMIN)) {
            throw new UserException("Cannot register with ADMIN role");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setLastLogin(LocalDateTime.now());
        User savedUser = userRepository.save(modelMapper.map(user, User.class));

        Authentication authentication = authenticate(
                user.getEmail(),
                user.getPassword()
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = jwtProvider.generateToken(authentication);
        return new AuthResponse(token, "User registered successfully", modelMapper.map(savedUser, UserDto.class), HttpStatus.CREATED);
    }

    private Authentication authenticate(String email, String password) {
        UserDetails userDetails = customUserImplementation.loadUserByUsername(email);
        if (userDetails == null) {
            throw new RuntimeException("User not found with email: " + email);
        }
        return new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(
                userDetails.getUsername(),
                null,
                userDetails.getAuthorities()
        );
    }

    @Override
    public AuthResponse login(LoginDto login) throws UserException {
        User user = userRepository.findByEmail(login.getEmail());
        if (user == null) {
            throw new UserException("User not found with email: " + login.getEmail());
        }
        if (!passwordEncoder.matches(login.getPassword(), user.getPassword())) {
            throw new UserException("Invalid password");
        }

        Authentication authentication = authenticate(
                login.getEmail(),
                login.getPassword()
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = jwtProvider.generateToken(authentication);

        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        return new AuthResponse(token, "User logged in successfully", modelMapper.map(user, UserDto.class), HttpStatus.CREATED);
    }
}
