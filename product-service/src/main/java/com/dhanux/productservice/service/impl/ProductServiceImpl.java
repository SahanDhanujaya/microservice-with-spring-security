package com.dhanux.productservice.service.impl;

import com.dhanux.productservice.exception.ProductException;
import com.dhanux.productservice.model.Product;
import com.dhanux.productservice.repository.ProductRepository;
import com.dhanux.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 15:45
 * @ProjectDetails microservice-with-spring-security-1
 */
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Product createProduct(Product product) throws ProductException {
        // You might want to set createdAt here if your model supports it
        return productRepository.save(product);
    }

    @Override
    public Product getProductById(String id) throws ProductException {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductException("Product not found with id: " + id));
    }

    @Override
    public Product updateProduct(Product product) throws ProductException {
        // Ensure the product exists before updating to avoid accidental creation
        Product existingProduct = getProductById(product.getId());
        product.setId(existingProduct.getId());
        product.setUpdatedAt(LocalDateTime.now());

        // Update fields (or just save the whole object if DTO mapping was handled in controller)
        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(String id) throws ProductException {
        if (!productRepository.existsById(id)) {
            throw new ProductException("Product cannot be deleted. ID not found: " + id);
        }
        productRepository.deleteById(id);
    }

    @Override
    public List<Product> getProductByStoreId(String storeId) throws ProductException {
        List<Product> products = productRepository.findByStoreId(storeId);
        if (products.isEmpty()) {
            throw new ProductException("No products found for store ID: " + storeId);
        }
        return products;
    }

    @Override
    public List<Product> searchProducts(String query) throws ProductException {
        if (query == null || query.trim().isEmpty()) {
            return productRepository.findAll();
        }
        return productRepository.searchProducts(query);
    }
}