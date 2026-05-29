package com.dhanux.storeservice.repository;

import com.dhanux.storeservice.model.Store;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 2026-01-21 00.19
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface StoreRepository extends MongoRepository<Store, String> {
    Store findByStoreAdmin(Long adminId);
    List<Store> findByEmployeeIdsContaining(String id);
}
