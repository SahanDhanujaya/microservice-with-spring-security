package com.dhanux.storeservice.service.impl;

import com.dhanux.storeservice.exception.StoreException;
import com.dhanux.storeservice.model.Store;
import com.dhanux.storeservice.repository.StoreRepository;
import com.dhanux.storeservice.service.StoreService;
import com.dhanux.storeservice.status.StoreStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 2026-01-21 00.20
 * @ProjectDetails microservice-with-spring-security-1
 */
@Service
@RequiredArgsConstructor
public class StoreServiceImpl implements StoreService {

    private final StoreRepository storeRepository;

    @Override
    public Store createStore(Store store, String token) throws StoreException {
        store.setCreatedAt(LocalDateTime.now());
        store.setUpdatedAt(LocalDateTime.now());
        store.setStoreStates(StoreStatus.PENDING);
        store.setEmployeeIds(new ArrayList<>());
        return storeRepository.save(store);
    }

    @Override
    public Store getStoreById(String id) throws StoreException {
        return storeRepository.findById(id)
                .orElseThrow(() -> new StoreException("Store not found with id: " + id));
    }

    @Override
    public Store updateStore(String id, Store storeDetails) throws StoreException {
        Store store = getStoreById(id);

        store.setBrand(storeDetails.getBrand());
        store.setDescription(storeDetails.getDescription());
        store.setStoreType(storeDetails.getStoreType());
        store.setStoreContact(storeDetails.getStoreContact());
        store.setUpdatedAt(LocalDateTime.now());

        return storeRepository.save(store);
    }

    @Override
    public void deleteStore(String id) throws StoreException {
        Store store = getStoreById(id);
        storeRepository.delete(store);
    }

    @Override
    public List<Store> getAllStores() throws StoreException {
        return storeRepository.findAll();
    }
    @Override
    public Store getStoreByStoreAdmin(Long adminId) throws StoreException {
        return storeRepository.findByStoreAdmin(adminId);

    }

    @Override
    public Store moderateStore(String storeId, String action) throws StoreException {
        Store store = getStoreById(storeId);

        if ("APPROVED".equalsIgnoreCase(action)) {
            store.setStoreStates(StoreStatus.APPROVED);
        } else if ("BLOCK".equalsIgnoreCase(action)) {
            store.setStoreStates(StoreStatus.DECLINED);
        } else {
            throw new StoreException("Invalid moderation action: " + action);
        }

        store.setUpdatedAt(LocalDateTime.now());
        return storeRepository.save(store);
    }


}
