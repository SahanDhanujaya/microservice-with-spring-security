package com.dhanux.customerservice.controller;

import java.util.List;
import com.dhanux.customerservice.dto.CustomerDto;
import com.dhanux.customerservice.exception.CustomerException;
import com.dhanux.customerservice.model.Customer;
import com.dhanux.customerservice.response.CustomerResponse;
import com.dhanux.customerservice.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 23:36
 * @ProjectDetails microservice-with-spring-security-1
 */

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;
    private final ModelMapper modelMapper;

    @PostMapping
    public ResponseEntity<CustomerResponse<CustomerDto>> createCustomer (
            @RequestBody @Valid CustomerDto customerDto
    ) {
        Customer customer = null;
        try {
            customer = customerService.createCustomer(
                    modelMapper.map(customerDto, Customer.class)
            );
        } catch (CustomerException e) {
           return ResponseEntity
                   .badRequest()
                   .body(new CustomerResponse<>(
                           "Failed to create customer: " + e.getMessage(),
                           null,
                           HttpStatus.INTERNAL_SERVER_ERROR
                   ));
        }
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new CustomerResponse<>(
                        "Customer created successfully",
                        modelMapper.map(customer, CustomerDto.class),
                        HttpStatus.CREATED
                ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse<CustomerDto>> getCustomerById (
            @PathVariable String id
    ) throws CustomerException {
        Customer customer = customerService.getCustomerById(id);
        return ResponseEntity
                .ok(new CustomerResponse<>(
                        "Customer fetched successfully",
                        modelMapper.map(customer, CustomerDto.class),
                        HttpStatus.OK
                ));
    }

    @GetMapping
    public ResponseEntity<CustomerResponse<List<CustomerDto>>> getAllCustomers ()
    {
        List<Customer> customers = null;
        try {
            customers = customerService.getAllCustomers();
        } catch (CustomerException e) {
            return ResponseEntity
                    .badRequest()
                    .body(new CustomerResponse<>(
                            "Failed to fetch customers: " + e.getMessage(),
                            null,
                            HttpStatus.INTERNAL_SERVER_ERROR
                    ));
        }
        List<CustomerDto> customerDtos = customers.stream()
                .map(customer -> modelMapper.map(customer, CustomerDto.class))
                .toList();
        return ResponseEntity
                .ok(new CustomerResponse<>(
                        "Customers fetched successfully",
                        customerDtos,
                        HttpStatus.OK
                ));
    }

    @PutMapping("{id}")
    public ResponseEntity<CustomerResponse<CustomerDto>> updateCustomer (
            @RequestBody @Valid CustomerDto customerDto,
            @PathVariable String id
    ) throws CustomerException {
        Customer customer = customerService.updateCustomer(
                id,
                modelMapper.map(customerDto, Customer.class)
        );
        return ResponseEntity
                .ok(new CustomerResponse<>(
                        "Customer updated successfully",
                        modelMapper.map(customer, CustomerDto.class),
                        HttpStatus.OK
                ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<CustomerResponse<Void>> deleteCustomer (
            @PathVariable String id
    ) throws CustomerException {
        customerService.deleteCustomer(id);
        return ResponseEntity
                .ok(new CustomerResponse<>(
                        "Customer deleted successfully",
                        null,
                        HttpStatus.OK
                ));
    }
}
