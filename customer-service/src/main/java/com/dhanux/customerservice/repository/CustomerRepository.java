package com.dhanux.customerservice.repository;

import com.dhanux.customerservice.model.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 23:31
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface CustomerRepository extends MongoRepository<Customer, String> {

}
