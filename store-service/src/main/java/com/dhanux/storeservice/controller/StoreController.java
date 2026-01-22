package com.dhanux.storeservice.controller;

import java.util.List;
import com.dhanux.storeservice.dto.StoreDto;
import com.dhanux.storeservice.exception.StoreException;
import com.dhanux.storeservice.model.Store;
import com.dhanux.storeservice.response.StoreResponse;
import com.dhanux.storeservice.service.StoreService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 2026-01-21 10.46
 * @ProjectDetails microservice-with-spring-security-1
 */

@RestController
@RequestMapping("/api/store")
@RequiredArgsConstructor
public class StoreController {
    /**
     * api/store/admin -> get -> get store created by current admin
     * api/store/employee -> get -> get store assigned to current employee
     * api/store/{storeId}/employee/list -> get -> get all employees assigned to a store can be accessed by ROLE_STORE_ADMIN, ROLE_BRANCH_MANAGER
     * api/store/add/employee -> post -> assign employee to store can be accessed by ROLE_STORE_ADMIN, ROLE_BRANCH_MANAGER
     * **/

    private final ModelMapper modelMapper;
    private final StoreService storeService;

    @GetMapping
    @PreAuthorize("hasRole('STORE_MANAGER')")
    public ResponseEntity<StoreResponse<List<StoreDto>>> getStores () throws StoreException {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(
                    new StoreResponse<>(
                            "Stores fetched successfully",
                            storeService.getAllStores()
                                    .stream()
                                    .map(store -> modelMapper.map(store, StoreDto.class))
                                    .toList(),
                            HttpStatus.OK
                    )
            );

        } catch (StoreException e) {
            throw new StoreException("Failed to fetch stores");
        }
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('STORE_MANAGER', 'ADMIN')")
    public ResponseEntity<StoreResponse<StoreDto>> createStore(
            @RequestBody @Valid StoreDto storeDto,
            @RequestHeader("Authorization") String authorizationHeader
    ) {
        String token = authorizationHeader.replace("Bearer ", "");
        Store createdStore = null;
        try {
            createdStore = storeService.createStore(
                    modelMapper.map(storeDto, Store.class),
                    token
            );
        } catch (StoreException e) {
            throw new RuntimeException(e);
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new StoreResponse<>(
                        "Store created successfully",
                        modelMapper.map(createdStore, StoreDto.class),
                        HttpStatus.CREATED
                ));
    }
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('STORE_MANAGER', 'BRANCH_MANAGER', 'CASHIER')")
    public ResponseEntity<StoreResponse<StoreDto>> getStoreById(
            @PathVariable String id)
            throws StoreException
    {
        Store store = storeService.getStoreById(id);
        return ResponseEntity.ok(new StoreResponse<>("Store details fetched",
                modelMapper.map(store, StoreDto.class), HttpStatus.OK));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('STORE_MANAGER')")
    public ResponseEntity<StoreResponse<StoreDto>> updateStore(
            @PathVariable String id,
            @RequestBody StoreDto storeDto)
            throws StoreException
    {
        Store updated = storeService.updateStore(id, modelMapper.map(storeDto, Store.class));
        return ResponseEntity.ok(new StoreResponse<>("Store updated successfully",
                modelMapper.map(updated, StoreDto.class), HttpStatus.OK));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('STORE_MANAGER')")
    public ResponseEntity<StoreResponse<String>> deleteStore(@PathVariable String id)
            throws StoreException
    {
        storeService.deleteStore(id);
        return ResponseEntity.ok(new StoreResponse<>("Store deleted successfully",
                id, HttpStatus.OK));
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('STORE_MANAGER')")
    public ResponseEntity<StoreResponse<StoreDto>> getStoreByAdmin(@RequestParam Long adminId)
            throws StoreException
    {
        Store stores = storeService.getStoreByStoreAdmin(adminId);
        return ResponseEntity.ok(new StoreResponse<>("Admin stores fetched",
                modelMapper.map(stores, StoreDto.class), HttpStatus.OK));
    }

    @GetMapping("/employee")
    @PreAuthorize("hasAnyRole('BRANCH_MANAGER', 'CASHIER', 'STORE_MANAGER')")
    public ResponseEntity<StoreResponse<StoreDto>> getStoresByEmployee(@RequestParam Long employeeId)
            throws StoreException
    {
        Store store = storeService.getStoreByStoreAdmin(employeeId);
        return ResponseEntity.ok(new StoreResponse<>("Employee stores fetched",
                modelMapper.map(store, StoreDto.class), HttpStatus.OK));
    }

    @PutMapping("/{storeId}/moderate")
    @PreAuthorize("hasRole('STORE_MANAGER')")
    public ResponseEntity<StoreResponse<StoreDto>> moderateStore(
            @PathVariable String storeId,
            @RequestParam String action) throws StoreException
    {
        Store store = storeService.moderateStore(storeId, action);
        return ResponseEntity.ok(new StoreResponse<>("Store status updated to " + action,
                modelMapper.map(store, StoreDto.class), HttpStatus.OK));
    }


}
