package com.dhanux.productservice.repository;

import java.util.List;
import com.dhanux.productservice.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 15:36
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface ProductRepository extends MongoRepository <Product, String> {
    List<Product> findByStoreId(String storeId);

    @Query("{ '$or': [ { 'name': { '$regex': ?0, '$options': 'i' } }, { 'description': { '$regex': ?0, '$options': 'i' } } ] }")
    List<Product> searchProducts(String query);
}
