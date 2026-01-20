package com.dhanux.userservice.repository;

import com.dhanux.userservice.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 20/01/2026 02:46
 * @ProjectDetails microservice-with-spring-security
 */
public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
