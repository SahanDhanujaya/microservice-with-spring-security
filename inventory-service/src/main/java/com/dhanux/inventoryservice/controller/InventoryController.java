package com.dhanux.inventoryservice.controller;

import java.util.List;
import com.dhanux.inventoryservice.dto.InventoryDto;
import com.dhanux.inventoryservice.exception.InventoryException;
import com.dhanux.inventoryservice.modal.Inventory;
import com.dhanux.inventoryservice.response.InventoryResponse;
import com.dhanux.inventoryservice.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 19:21
 * @ProjectDetails microservice-with-spring-security-1
 */
@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;
    private final ModelMapper modelMapper;

    @PostMapping
    @PreAuthorize("hasRole('STORE_MANAGER')")
    public ResponseEntity<InventoryResponse<InventoryDto>> createInventory(
            @RequestBody InventoryDto inventoryDto
    )
    {
        Inventory createdInventory = null;
        try {
            createdInventory = inventoryService.createInventory(modelMapper.map(inventoryDto, Inventory.class));
        } catch (InventoryException e) {
            return ResponseEntity.status(400)
                    .body(new InventoryResponse<>(
                            "Inventory Creation Failed: " + e.getMessage(),
                            null,
                            HttpStatus.BAD_REQUEST
                    ));
        }
        return ResponseEntity.status(201)
                .body(new InventoryResponse<>(
                        "Inventory Created Successfully",
                        modelMapper.map(createdInventory, InventoryDto.class),
                        HttpStatus.CREATED
                ));
    }

    @PutMapping("/{inventoryId}")
    @PreAuthorize("hasRole('STORE_MANAGER')")
    public ResponseEntity<InventoryResponse<InventoryDto>> updateInventory(
            @PathVariable String inventoryId,
            @RequestBody InventoryDto inventoryDto
    )
    {
        Inventory updatedInventory = null;
        try {
            updatedInventory = inventoryService.updateInventory(
                    inventoryId,
                    modelMapper.map(inventoryDto, Inventory.class)
            );
        } catch (InventoryException e) {
            return ResponseEntity.status(400)
                    .body(new InventoryResponse<>(
                            "Inventory Update Failed: " + e.getMessage(),
                            null,
                            HttpStatus.BAD_REQUEST
                    ));
        }
        return ResponseEntity.status(200)
                .body(new InventoryResponse<>(
                        "Inventory Updated Successfully",
                        modelMapper.map(updatedInventory, InventoryDto.class),
                        HttpStatus.OK
                ));
    }

    @GetMapping("/{inventoryId}")
    @PreAuthorize("hasAnyRole('STORE_MANAGER','EMPLOYEE')")
    public ResponseEntity<InventoryResponse<InventoryDto>> getInventoryById(
            @PathVariable String inventoryId
    )
    {
        Inventory inventory = null;
        try {
            inventory = inventoryService.getInventoryById(inventoryId);
        } catch (InventoryException e) {
            return ResponseEntity.status(404)
                    .body(new InventoryResponse<>(
                            "Inventory Not Found: " + e.getMessage(),
                            null,
                            HttpStatus.NOT_FOUND
                    ));
        }
        return ResponseEntity.status(200)
                .body(new InventoryResponse<>(
                        "Inventory Retrieved Successfully",
                        modelMapper.map(inventory, InventoryDto.class),
                        HttpStatus.OK
                ));
    }

    @GetMapping("/product/{productId}")
    @PreAuthorize("hasAnyRole('STORE_MANAGER','EMPLOYEE')")
    public ResponseEntity<InventoryResponse<InventoryDto>> getInventoryByProductId(
            @PathVariable String productId
    )
    {
        Inventory inventory = null;
        try {
            inventory = inventoryService.getInventoryBySpecificProductCode(productId);
        } catch (InventoryException e) {
            return ResponseEntity.status(404)
                    .body(new InventoryResponse<>(
                            "Inventory Not Found: " + e.getMessage(),
                            null,
                            HttpStatus.NOT_FOUND
                    ));
        }
        return ResponseEntity.status(200)
                .body(new InventoryResponse<>(
                        "Inventory Retrieved Successfully",
                        modelMapper.map(inventory, InventoryDto.class),
                        HttpStatus.OK
                ));
    }

    @GetMapping("/branch/{branchId}")
    @PreAuthorize("hasAnyRole('STORE_MANAGER','EMPLOYEE')")
    public ResponseEntity<InventoryResponse<List<InventoryDto>>> getInventoriesByBranchId(
            @PathVariable String branchId
    )
    {
        java.util.List<Inventory> inventories = null;
        try {
            inventories = inventoryService.getAllInventoriesBySpecificBranch(branchId);
        } catch (InventoryException e) {
            return ResponseEntity.status(404)
                    .body(new InventoryResponse<>(
                            "Inventories Not Found: " + e.getMessage(),
                            null,
                            HttpStatus.NOT_FOUND
                    ));
        }
        java.util.List<InventoryDto> inventoryDtos = inventories.stream()
                .map(inventory -> modelMapper.map(inventory, InventoryDto.class))
                .toList();
        return ResponseEntity.status(200)
                .body(new InventoryResponse<>(
                        "Inventories Retrieved Successfully",
                        inventoryDtos,
                        HttpStatus.OK
                ));
    }

    @DeleteMapping("/{inventoryId}")
    @PreAuthorize("hasRole('STORE_MANAGER')")
    public ResponseEntity<InventoryResponse<Void>> deleteInventory(
            @PathVariable String inventoryId
    )
    {
        try {
            inventoryService.deleteInventory(inventoryId);
        } catch (InventoryException e) {
            return ResponseEntity.status(404)
                    .body(new InventoryResponse<>(
                            "Inventory Deletion Failed: " + e.getMessage(),
                            null,
                            HttpStatus.NOT_FOUND
                    ));
        }
        return ResponseEntity.status(200)
                .body(new InventoryResponse<>(
                        "Inventory Deleted Successfully",
                        null,
                        HttpStatus.OK
                ));
    }

}
