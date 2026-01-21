package com.dhanux.storeservice.controller;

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
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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
     * api/store -> post -> create store only can be accessed by ROLE_STORE_ADMIN ROLE
     * api/store/{id} -> get -> get store details can be accessed by ROLE_STORE_ADMIN, ROLE_BRANCH_MANAGER, ROLE_CASHIER
     * api/store/{id} -> put -> update store details can be accessed by ROLE_STORE_ADMIN ROLE
     * api/store/{id} -> delete -> delete store can be accessed by logged in ADMIN ROLE
     * api/store/admin -> get -> get store created by current admin
     * api/store/employee -> get -> get store assigned to current employee
     * api/store/{storeId}/employee/list -> get -> get all employees assigned to a store can be accessed by ROLE_STORE_ADMIN, ROLE_BRANCH_MANAGER
     * api/store/add/employee -> post -> assign employee to store can be accessed by ROLE_STORE_ADMIN, ROLE_BRANCH_MANAGER
     * api/store -> get -> get all stores can be accessed by logged in ADMIN ROLE
     * api/store/{storeId}/moderate?action=APPROVED -> put -> block or unblock store can be accessed by logged in ADMIN ROLE
     * **/

    private final StoreService storeService;
    private final ModelMapper modelMapper;

    @GetMapping
    @PreAuthorize("hasRole('STORE_MANAGER')")
    public String getStores () {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        authentication.getAuthorities().forEach(authority -> {
            System.out.println("Authority: " + authority.getAuthority());
        });
        return "Get Stores Endpoint";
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

        StoreDto responseDto = modelMapper.map(createdStore, StoreDto.class);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new StoreResponse<>(
                        "Store created successfully",
                        responseDto,
                        HttpStatus.CREATED
                ));
    }

}
