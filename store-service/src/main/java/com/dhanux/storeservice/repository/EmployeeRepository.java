package com.dhanux.storeservice.repository;

import com.dhanux.storeservice.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 13:56
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface EmployeeRepository extends MongoRepository<Employee, String> {
}
