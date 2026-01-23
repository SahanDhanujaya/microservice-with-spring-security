package com.dhanux.customerservice.service.impl;

import com.dhanux.customerservice.exception.CustomerException;
import com.dhanux.customerservice.model.Customer;
import com.dhanux.customerservice.repository.CustomerRepository;
import com.dhanux.customerservice.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 23:32
 * @ProjectDetails microservice-with-spring-security-1
 */
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public Customer createCustomer(Customer customer) throws CustomerException {
        if (customer == null) {
            throw new CustomerException("Customer cannot be null");
        }
        customer.setCreatedAt(LocalDateTime.now());
        customer.setUpdatedAt(LocalDateTime.now());
        return customerRepository.save(customer);
    }

    @Override
    public Customer getCustomerById(String id) throws CustomerException {
        return customerRepository.findById(id)
                .orElseThrow(() -> new CustomerException("Customer not found with id: " + id));
    }

    @Override
    public Customer updateCustomer(String id, Customer customer) throws CustomerException {
        if (customerRepository.existsById(id)) {
            customer.setId(id);
            customer.setUpdatedAt(LocalDateTime.now());
            return customerRepository.save(customer);
        } else {
            throw new CustomerException("Customer not found with id: " + id);
        }
    }

    @Override
    public void deleteCustomer(String id) throws CustomerException {
        if (customerRepository.existsById(id)) {
            customerRepository.deleteById(id);
        } else {
            throw new CustomerException("Customer not found with id: " + id);
        }
    }

    @Override
    public List<Customer> getAllCustomers() throws CustomerException {
        return customerRepository.findAll();
    }
}
