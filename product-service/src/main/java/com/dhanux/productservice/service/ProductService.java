package com.dhanux.productservice.service;

import java.util.List;
import com.dhanux.productservice.exception.ProductException;
import com.dhanux.productservice.model.Product;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 15:45
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface ProductService {
    Product createProduct(Product product) throws ProductException;

    Product getProductById(String id) throws ProductException;

    Product updateProduct(Product product) throws ProductException;

    void deleteProduct(String id) throws ProductException;

    List<Product> getProductByStoreId(String storeId) throws ProductException;

    List<Product> searchProducts(String query) throws ProductException;
}
