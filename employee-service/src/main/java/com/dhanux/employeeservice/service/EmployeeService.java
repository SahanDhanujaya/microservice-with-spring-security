package com.dhanux.employeeservice.service;

import java.util.List;
import com.dhanux.employeeservice.exception.EmployeeException;
import com.dhanux.employeeservice.model.Employee;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 22:09
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface EmployeeService {
    Employee createEmployee(Employee employee) throws EmployeeException;
    Employee updateEmployee(String id, Employee employee) throws EmployeeException;
    Employee getEmployeeById(String id) throws EmployeeException;
    void deleteEmployee(String id) throws EmployeeException;
    List<Employee> getEmployeesAssignedToBranch(String branchId) throws EmployeeException;
    List<Employee> getEmployeesAssignedToStore(String storeId) throws EmployeeException;
}
