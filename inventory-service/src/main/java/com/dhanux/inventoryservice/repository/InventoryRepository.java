package com.dhanux.inventoryservice.repository;

import java.util.List;
import com.dhanux.inventoryservice.modal.Inventory;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 19:18
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface InventoryRepository extends MongoRepository<Inventory, String> {
    Inventory findByProductId(String productId);
    List<Inventory> findAllByBranchId(String branchId);
}
