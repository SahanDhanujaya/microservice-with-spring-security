package com.dhanux.customerservice.service;

import java.util.List;
import com.dhanux.customerservice.exception.CustomerException;
import com.dhanux.customerservice.model.Customer;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 23:31
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface CustomerService {
    Customer createCustomer(Customer customer) throws CustomerException;
    Customer getCustomerById(String id) throws CustomerException;
    Customer updateCustomer(String id, Customer customer) throws CustomerException;
    void deleteCustomer(String id) throws CustomerException;
    List<Customer> getAllCustomers() throws CustomerException;
}
