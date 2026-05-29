package com.dhanux.inventoryservice.service.impl;

import com.dhanux.inventoryservice.exception.InventoryException;
import com.dhanux.inventoryservice.modal.Inventory;
import com.dhanux.inventoryservice.repository.InventoryRepository;
import com.dhanux.inventoryservice.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 19:20
 * @ProjectDetails microservice-with-spring-security-1
 */
@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    @Override
    public Inventory createInventory(Inventory inventory) throws InventoryException {
        if (inventory.getQuantity() < 0) {
            throw new InventoryException("Quantity cannot be negative");
        } else if (inventory.getProductId() == null || inventory.getProductId().isEmpty()) {
            throw new InventoryException("Product ID cannot be null or empty");
        } else if (inventory.getBranchId() == null || inventory.getBranchId().isEmpty()) {
            throw new InventoryException("Branch ID cannot be null or empty");
        }
        inventory.setCreatedAt(LocalDateTime.now());
        inventory.setUpdatedAt(LocalDateTime.now());
        return inventoryRepository.save(inventory);
    }

    @Override
    public Inventory updateInventory(String inventoryId, Inventory inventory) throws InventoryException {
        return inventoryRepository.findById(inventoryId).map(existingInventory -> {
            if (inventory.getQuantity() != null) {
                if (inventory.getQuantity() < 0) {
                    throw new RuntimeException("Quantity cannot be negative");
                }
                existingInventory.setQuantity(inventory.getQuantity());
            }
            if (inventory.getProductId() != null && !inventory.getProductId().isEmpty()) {
                existingInventory.setProductId(inventory.getProductId());
            }
            if (inventory.getBranchId() != null && !inventory.getBranchId().isEmpty()) {
                existingInventory.setBranchId(inventory.getBranchId());
            }
            existingInventory.setName(inventory.getName());
            existingInventory.setUpdatedAt(LocalDateTime.now());
            return inventoryRepository.save(existingInventory);
        }).orElseThrow(() -> new InventoryException("Inventory not found with ID: " + inventoryId));
    }

    @Override
    public Inventory getInventoryById(String inventoryId) throws InventoryException {
        return inventoryRepository.findById(inventoryId)
                .orElseThrow(() -> new InventoryException("Inventory not found with ID: " + inventoryId));
    }

    @Override
    public void deleteInventory(String inventoryId) throws InventoryException {
        if (!inventoryRepository.existsById(inventoryId)) {
            throw new InventoryException("Inventory not found with ID: " + inventoryId);
        }
        inventoryRepository.deleteById(inventoryId);
    }

    @Override
    public Inventory getInventoryBySpecificProductCode(String productId) throws InventoryException {
        if (productId == null || productId.isEmpty()) {
            throw new InventoryException("Product ID cannot be null or empty");
        }
        return inventoryRepository.findByProductId(productId);
    }

    @Override
    public List<Inventory> getAllInventoriesBySpecificBranch(String branchId) throws InventoryException {
        if (branchId == null || branchId.isEmpty()) {
            throw new InventoryException("Branch ID cannot be null or empty");
        }
        return inventoryRepository.findAllByBranchId(branchId);
    }
}
