package com.dhanux.employeeservice.repository;

import java.util.List;
import com.dhanux.employeeservice.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 19:18
 * @ProjectDetails microservice-with-spring-security-1
 */

public interface EmployeeRepository extends MongoRepository<Employee, String> {
    List<Employee> findByBranchId(String branchId);
    List<Employee> findByStoreId(String storeId);
}
