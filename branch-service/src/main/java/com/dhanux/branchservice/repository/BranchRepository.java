package com.dhanux.branchservice.repository;

import com.dhanux.branchservice.model.Branch;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.*;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 01:20
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface BranchRepository extends MongoRepository<Branch, String > {
    List<Branch> findByStoreId(String storeId);
}
