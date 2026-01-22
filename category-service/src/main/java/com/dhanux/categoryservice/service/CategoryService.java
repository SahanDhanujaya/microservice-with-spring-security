package com.dhanux.categoryservice.service;

import java.util.List;
import com.dhanux.categoryservice.exception.CategoryException;
import com.dhanux.categoryservice.model.Category;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 20:11
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface CategoryService {
    Category createCategory(Category category) throws CategoryException;
    Category updateCategory(String id, Category category) throws CategoryException;
    void deleteCategory(String id) throws CategoryException;
    List<Category> getCategoriesByStoreId(String storeId) throws CategoryException;

}
