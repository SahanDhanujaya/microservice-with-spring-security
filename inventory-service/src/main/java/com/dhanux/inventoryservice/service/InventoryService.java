package com.dhanux.inventoryservice.service;

import java.util.List;
import com.dhanux.inventoryservice.exception.InventoryException;
import com.dhanux.inventoryservice.modal.Inventory;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 19:20
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface InventoryService {
    Inventory createInventory(Inventory inventory) throws InventoryException;
    Inventory updateInventory(String inventoryId, Inventory inventory) throws InventoryException;
    Inventory getInventoryById(String inventoryId) throws InventoryException;
    void deleteInventory(String inventoryId) throws InventoryException;
    Inventory getInventoryBySpecificProductCode(String productId) throws InventoryException;
    List<Inventory> getAllInventoriesBySpecificBranch(String branchId) throws InventoryException;
}
