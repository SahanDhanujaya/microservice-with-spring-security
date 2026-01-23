package com.dhanux.employeeservice.service.impl;

import com.dhanux.employeeservice.exception.EmployeeException;
import com.dhanux.employeeservice.model.Employee;
import com.dhanux.employeeservice.repository.EmployeeRepository;
import com.dhanux.employeeservice.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 22:09
 * @ProjectDetails microservice-with-spring-security-1
 */

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public Employee createEmployee(Employee employee) throws EmployeeException {
        if (employee == null) {
            throw new EmployeeException("Employee data cannot be null");
        }
        employee.setCreatedAt(LocalDateTime.now());
        employee.setUpdatedAt(LocalDateTime.now());
        return employeeRepository.save(employee);

    }

    @Override
    public Employee updateEmployee(String id, Employee employee) throws EmployeeException {
        return employeeRepository.findById(id).map(existingEmployee -> {
            if (employee.getFullName() != null && !employee.getFullName().isEmpty()) {
                existingEmployee.setFullName(employee.getFullName());
            }
            if (employee.getEmail() != null && !employee.getEmail().isEmpty()) {
                existingEmployee.setEmail(employee.getEmail());
            }
            if (employee.getPhone() != null && !employee.getPhone().isEmpty()) {
                existingEmployee.setPhone(employee.getPhone());
            }
            if (employee.getRole() != null) {
                existingEmployee.setRole(employee.getRole());
            }
            if (employee.getPassword() != null && !employee.getPassword().isEmpty()) {
                existingEmployee.setPassword(employee.getPassword());
            }
            if (employee.getBranchId() != null && !employee.getBranchId().isEmpty()) {
                existingEmployee.setBranchId(employee.getBranchId());
            }
            if (employee.getStoreId() != null && !employee.getStoreId().isEmpty()) {
                existingEmployee.setStoreId(employee.getStoreId());
            }
            existingEmployee.setUpdatedAt(LocalDateTime.now());
            return employeeRepository.save(existingEmployee);
        }).orElseThrow(() -> new EmployeeException("Employee not found with ID: " + id));
    }

    @Override
    public Employee getEmployeeById(String id) throws EmployeeException {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeException("Employee not found with ID: " + id));
    }

    @Override
    public void deleteEmployee(String id) throws EmployeeException {
        if (!employeeRepository.existsById(id)) {
            throw new EmployeeException("Employee not found with ID: " + id);
        }
        employeeRepository.deleteById(id);
    }

    @Override
    public List<Employee> getEmployeesAssignedToBranch(String branchId) throws EmployeeException {
        return employeeRepository.findByBranchId(branchId);
    }

    @Override
    public List<Employee> getEmployeesAssignedToStore(String storeId) throws EmployeeException {
        return employeeRepository.findByStoreId(storeId);
    }
}
