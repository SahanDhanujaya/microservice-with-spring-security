package com.dhanux.storeservice.service;

import com.dhanux.storeservice.dto.EmployeeDto;
import com.dhanux.storeservice.exception.StoreException;
import com.dhanux.storeservice.model.Employee;
import com.dhanux.storeservice.model.Store;

import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 2026-01-21 00.20
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface StoreService {
    Store createStore(Store store, String token) throws StoreException;
    Store getStoreById(String id) throws StoreException;

    Store updateStore(String id, Store storeDetails) throws StoreException;

    void deleteStore(String id) throws StoreException;

    List<Store> getAllStores() throws StoreException;
    // api/store/admin -> get stores created by current admin

    Store getStoreByStoreAdmin(Long adminId) throws StoreException;

    // api/store/{storeId}/moderate?action=APPROVED -> block/unblock
    Store moderateStore(String storeId, String action) throws StoreException;

    Employee addEmployeeToStore(Employee employee) throws StoreException;

    List<Employee> getEmployeesByStoreId(String storeId) throws StoreException;
}
