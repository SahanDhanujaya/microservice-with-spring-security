package com.dhanux.storeservice.service.impl;

import com.dhanux.storeservice.configuration.JwtProvider;
import com.dhanux.storeservice.exception.StoreException;
import com.dhanux.storeservice.model.Store;
import com.dhanux.storeservice.repository.StoreRepository;
import com.dhanux.storeservice.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 2026-01-21 00.20
 * @ProjectDetails microservice-with-spring-security-1
 */
@Service
@RequiredArgsConstructor
public class StoreServiceImpl implements StoreService {

    private final StoreRepository storeRepository;
    private final JwtProvider jwtProvider;

    @Override
    public Store createStore(Store store, String token) throws StoreException {
        if (store == null) {
            throw new StoreException("Store cannot be null");
        }
        return storeRepository.save(store);
    }
}
