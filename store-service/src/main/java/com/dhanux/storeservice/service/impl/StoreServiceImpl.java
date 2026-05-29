package com.dhanux.storeservice.service.impl;

import com.dhanux.storeservice.exception.StoreException;
import com.dhanux.storeservice.model.Employee;
import com.dhanux.storeservice.model.Store;
import com.dhanux.storeservice.repository.EmployeeRepository;
import com.dhanux.storeservice.repository.StoreRepository;
import com.dhanux.storeservice.service.StoreService;
import com.dhanux.storeservice.status.StoreStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    private final EmployeeRepository employeeRepository;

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

        store.setId(storeDetails.getId());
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

    @Override
    @Transactional // Ensures both saves succeed or both fail
    public Employee addEmployeeToStore(Employee employee) throws StoreException {

        // 1. Check if employee is already assigned to ANY store
        // Use the specific repository method we discussed
        List<Store> existingAssignment = storeRepository.findByEmployeeIdsContaining(employee.getId());

        if (!existingAssignment.isEmpty()) {
            throw new StoreException("Employee with ID " + employee.getId() + " is already assigned to a store");
        }

        // 2. Save the Employee first to ensure we have a valid ID
        Employee savedEmployee = employeeRepository.save(employee);

        // 3. Fetch the target store
        Store store = storeRepository.findById(savedEmployee.getStoreId())
                .orElseThrow(() -> new StoreException("Target store not found with ID: " + savedEmployee.getStoreId()));

        // 4. Update Store's employee list
        if (store.getEmployeeIds() == null) {
            store.setEmployeeIds(new ArrayList<>());
        }

        // Add the ID and update timestamp
        store.getEmployeeIds().add(savedEmployee.getId());
        store.setUpdatedAt(LocalDateTime.now());

        // 5. Persist the store update
        storeRepository.save(store);

        return savedEmployee;
    }

    @Override
    public List<Employee> getEmployeesByStoreId(String storeId) throws StoreException {
        // 1. Find the store
        Store store = storeRepository.findById(storeId)
                .orElseThrow(() -> new StoreException("Store not found with id: " + storeId));

        // 2. Get the list of IDs
        List<String> employeeIds = store.getEmployeeIds();

        // 3. If no employees are assigned, return an empty list immediately
        if (employeeIds == null || employeeIds.isEmpty()) {
            return new ArrayList<>();
        }

        // 4. Fetch all employees whose IDs are in that list
        // This assumes you have 'findAllById' in your EmployeeRepository
        return employeeRepository.findAllById(employeeIds);
    }


}
