package com.dhanux.storeservice.service;

import com.dhanux.storeservice.exception.StoreException;
import com.dhanux.storeservice.model.Store;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 2026-01-21 00.20
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface StoreService {
    Store createStore(Store store, String token) throws StoreException;
}
