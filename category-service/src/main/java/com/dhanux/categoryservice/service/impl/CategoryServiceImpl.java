package com.dhanux.categoryservice.service.impl;

import com.dhanux.categoryservice.exception.CategoryException;
import com.dhanux.categoryservice.model.Category;
import com.dhanux.categoryservice.repository.CategoryRepository;
import com.dhanux.categoryservice.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 20:12
 * @ProjectDetails microservice-with-spring-security-1
 */
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public Category createCategory(Category category) throws CategoryException {
        if (categoryRepository.existsByName(category.getName())) {
            throw new CategoryException("Category with name " + category.getName() + " already exists.");
        } else if (category.getName() == null || category.getName().isEmpty()) {
            throw new CategoryException("Category name cannot be null or empty.");
        }
        category.setCreatedAt(LocalDateTime.now());
        category.setUpdatedAt(LocalDateTime.now());
        return categoryRepository.save(category);
    }

    @Override
    public Category updateCategory(String id, Category category) throws CategoryException {
        if (!categoryRepository.existsById(id)) {
            throw new CategoryException("Category with id " + id + " does not exist.");
        } else if (category.getName() == null || category.getName().isEmpty()) {
            throw new CategoryException("Category name cannot be null or empty.");
        }
        category.setId(id);
        category.setUpdatedAt(LocalDateTime.now());
        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(String id) throws CategoryException {
        if (!categoryRepository.existsById(id)) {
            throw new CategoryException("Category with id " + id + " does not exist.");
        }
        categoryRepository.deleteById(id);
    }

    @Override
    public List<Category> getCategoriesByStoreId(String storeId) throws CategoryException {
        List<Category> categories = categoryRepository.findByStoreIds(new String[]{String.valueOf(storeId)});
        if (categories.isEmpty()) {
            throw new CategoryException("No categories found for store id " + storeId);
        }
        return categories;
    }
}
