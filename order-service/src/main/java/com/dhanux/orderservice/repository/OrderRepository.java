package com.dhanux.orderservice.repository;

import java.time.LocalDateTime;
import java.util.List;
import com.dhanux.orderservice.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 00:21
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface OrderRepository extends MongoRepository<Order,String> {
    boolean existsByBranchId(String branchId);

    boolean existsByUserId(String userId);

    boolean existsByCustomerId(String customerId);

    List<Order> findByBranchId(String branchId);

    List<Order> findByUserId(String userId);

    List<Order> findByCustomerId(String customerId);

    boolean existsByBranchIdAndCreatedAtBetween(String branchId, LocalDateTime startOfDay, LocalDateTime endOfDay);

    List<Order> findByBranchIdAndCreatedAtBetween(String branchId, LocalDateTime startOfDay, LocalDateTime endOfDay);
}
