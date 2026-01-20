package com.dhanux.authservice.repository;

import com.dhanux.authservice.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;


/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 20/01/2026 01:28
 * @ProjectDetails microservice-with-spring-security
 */
public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
