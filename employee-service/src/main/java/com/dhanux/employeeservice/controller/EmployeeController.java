package com.dhanux.employeeservice.controller;

import com.dhanux.employeeservice.dto.EmployeeDto;
import com.dhanux.employeeservice.exception.EmployeeException;
import com.dhanux.employeeservice.model.Employee;
import com.dhanux.employeeservice.response.EmployeeResponse;
import com.dhanux.employeeservice.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 22:29
 * @ProjectDetails microservice-with-spring-security-1
 */

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;;
    private final ModelMapper modelMapper;

    @PostMapping
    @PreAuthorize("hasAnyRole('BRANCH_ADMIN','BRANCH_MANAGER')")
    public ResponseEntity<EmployeeResponse<EmployeeDto>> createEmployee(
            @RequestBody @Valid EmployeeDto employeeDto
    ) {
        Employee employee = null;
        try {
            employee = employeeService.createEmployee(
                    modelMapper.map(employeeDto, com.dhanux.employeeservice.model.Employee.class)
            );
        } catch (EmployeeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(
                            new EmployeeResponse<>(
                                    "Failed to create employee: " + e.getMessage(),
                                    null,
                                    null
                            )
                    );
        }
        return ResponseEntity
                .ok(
                        new EmployeeResponse<>(
                                "Employee created successfully",
                                modelMapper.map(employee, EmployeeDto.class),
                                null
                        )
                );
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('BRANCH_ADMIN','BRANCH_MANAGER')")
    public ResponseEntity<EmployeeResponse<EmployeeDto>> updateEmployee(
            @PathVariable String id,
            @RequestBody @Valid EmployeeDto employeeDto
    ) {
        Employee employee = null;
        try {
            employee = employeeService.updateEmployee(
                    id,
                    modelMapper.map(employeeDto, com.dhanux.employeeservice.model.Employee.class)
            );
        } catch (EmployeeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(
                            new EmployeeResponse<>(
                                    "Failed to update employee: " + e.getMessage(),
                                    null,
                                    null
                            )
                    );
        }
        return ResponseEntity
                .ok(
                        new EmployeeResponse<>(
                                "Employee updated successfully",
                                modelMapper.map(employee, EmployeeDto.class),
                                null
                        )
                );
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('BRANCH_ADMIN','BRANCH_MANAGER','EMPLOYEE')")
    public ResponseEntity<EmployeeResponse<EmployeeDto>> getEmployeeById(
            @PathVariable String id
    ) {
        Employee employee = null;
        try {
            employee = employeeService.getEmployeeById(id);
        } catch (EmployeeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(
                            new EmployeeResponse<>(
                                    "Failed to fetch employee: " + e.getMessage(),
                                    null,
                                    null
                            )
                    );
        }
        return ResponseEntity
                .ok(
                        new EmployeeResponse<>(
                                "Employee fetched successfully",
                                modelMapper.map(employee, EmployeeDto.class),
                                null
                        )
                );
    }

    @GetMapping("/branch/{branchId}")
    @PreAuthorize("hasAnyRole('BRANCH_ADMIN','BRANCH_MANAGER')")
    public ResponseEntity<EmployeeResponse<java.util.List<EmployeeDto>>> getEmployeesByBranchId(
            @PathVariable String branchId
    ) {
        java.util.List<Employee> employees = null;
        try {
            employees = employeeService.getEmployeesAssignedToBranch(branchId);
        } catch (EmployeeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(
                            new EmployeeResponse<>(
                                    "Failed to fetch employees: " + e.getMessage(),
                                    null,
                                    null
                            )
                    );
        }
        java.util.List<EmployeeDto> employeeDtos = employees.stream()
                .map(employee -> modelMapper.map(employee, EmployeeDto.class))
                .toList();
        return ResponseEntity
                .ok(
                        new EmployeeResponse<>(
                                "Employees fetched successfully",
                                employeeDtos,
                                null
                        )
                );
    }

    @GetMapping("/store/{storeId}")
    @PreAuthorize("hasAnyRole('BRANCH_ADMIN','BRANCH_MANAGER')")
    public ResponseEntity<EmployeeResponse<java.util.List<EmployeeDto>>> getEmployeesByStoreId(
            @PathVariable String storeId
    ) {
        java.util.List<Employee> employees = null;
        try {
            employees = employeeService.getEmployeesAssignedToStore(storeId);
        } catch (EmployeeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(
                            new EmployeeResponse<>(
                                    "Failed to fetch employees: " + e.getMessage(),
                                    null,
                                    null
                            )
                    );
        }
        java.util.List<EmployeeDto> employeeDtos = employees.stream()
                .map(employee -> modelMapper.map(employee, EmployeeDto.class))
                .toList();
        return ResponseEntity
                .ok(
                        new EmployeeResponse<>(
                                "Employees fetched successfully",
                                employeeDtos,
                                null
                        )
                );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('BRANCH_ADMIN','BRANCH_MANAGER')")
    public ResponseEntity<EmployeeResponse<Void>> deleteEmployee(
            @PathVariable String id
    ) {
        try {
            employeeService.deleteEmployee(id);
        } catch (EmployeeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(
                            new EmployeeResponse<>(
                                    "Failed to delete employee: " + e.getMessage(),
                                    null,
                                    null
                            )
                    );
        }
        return ResponseEntity
                .ok(
                        new EmployeeResponse<>(
                                "Employee deleted successfully",
                                null,
                                null
                        )
                );
    }
}
