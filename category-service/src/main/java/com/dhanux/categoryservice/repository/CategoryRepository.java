package com.dhanux.categoryservice.repository;

import java.util.List;
import com.dhanux.categoryservice.model.Category;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 20:09
 * @ProjectDetails microservice-with-spring-security-1
 */

public interface CategoryRepository extends MongoRepository<Category, String> {

    boolean existsByName(String name);

    List<Category> findByStoreIds(String[] storeId);
}
