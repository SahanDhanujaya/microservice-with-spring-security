package com.dhanux.categoryservice.controller;

import java.util.List;
import com.dhanux.categoryservice.dto.CategoryDto;
import com.dhanux.categoryservice.exception.CategoryException;
import com.dhanux.categoryservice.model.Category;
import com.dhanux.categoryservice.response.CategoryResponse;
import com.dhanux.categoryservice.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 20:13
 * @ProjectDetails microservice-with-spring-security-1
 */
@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    /*
    * /api/categories [POST]
    * /api/categories/store/{storeId} [GET]
    * /api/categories/{id} [PUT]
    * /api/categories/{id} [DELETE]
    * */
    private final CategoryService categoryService;
    private final ModelMapper modelMapper;

    @PostMapping
    @PreAuthorize("hasAnyRole('STORE_MANAGER', 'STORE_ADMIN')")
    public ResponseEntity<CategoryResponse<CategoryDto>> createCategory(
            @RequestBody CategoryDto categoryDto
    ) {
        Category createdCategory = null;
        try {
            createdCategory  = categoryService.createCategory(modelMapper.map(categoryDto, Category.class));
        } catch (CategoryException e) {
            return new ResponseEntity<>(
                    new CategoryResponse<>("Failed to create category: " + e.getMessage(), null, HttpStatus.BAD_REQUEST),
                    HttpStatus.BAD_REQUEST
            );
        }
        return new ResponseEntity<>(
                new CategoryResponse<>("Category created successfully",
                        modelMapper.map(createdCategory, CategoryDto.class), HttpStatus.CREATED),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/store/{storeId}")
    public ResponseEntity<CategoryResponse<java.util.List<CategoryDto>>> getCategoriesByStoreId(
            @PathVariable String storeId
    ) {
        List<Category> categories = null;
        try {
            categories = categoryService.getCategoriesByStoreId(storeId);
        } catch (CategoryException e) {
            return new ResponseEntity<>(
                    new CategoryResponse<>("Failed to fetch categories: " + e.getMessage(), null, HttpStatus.NOT_FOUND),
                    HttpStatus.NOT_FOUND
            );
        }
        java.util.List<CategoryDto> categoryDtos = categories.stream()
                .map(category -> modelMapper.map(category, CategoryDto.class))
                .toList();
        return new ResponseEntity<>(
                new CategoryResponse<>("Categories fetched successfully", categoryDtos, HttpStatus.OK),
                HttpStatus.OK
        );
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('STORE_MANAGER', 'STORE_ADMIN')" )
    public ResponseEntity<CategoryResponse<CategoryDto>> updateCategory(
            @PathVariable String id,
            @RequestBody CategoryDto categoryDto
    ) {
        Category updatedCategory = null;
        try {
            updatedCategory = categoryService.updateCategory(id, modelMapper.map(categoryDto, Category.class));
        } catch (CategoryException e) {
            return new ResponseEntity<>(
                    new CategoryResponse<>("Failed to update category: " + e.getMessage(), null, HttpStatus.BAD_REQUEST),
                    HttpStatus.BAD_REQUEST
            );
        }
        return new ResponseEntity<>(
                new CategoryResponse<>("Category updated successfully",
                        modelMapper.map(updatedCategory, CategoryDto.class), HttpStatus.OK),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('STORE_MANAGER', 'STORE_ADMIN')")
    public ResponseEntity<CategoryResponse<Void>> deleteCategory(
            @PathVariable String id
    ) {
        try {
            categoryService.deleteCategory(id);
        } catch (CategoryException e) {
            return new ResponseEntity<>(
                    new CategoryResponse<>("Failed to delete category: " + e.getMessage(), null, HttpStatus.BAD_REQUEST),
                    HttpStatus.BAD_REQUEST
            );
        }
        return new ResponseEntity<>(
                new CategoryResponse<>("Category deleted successfully", null, HttpStatus.OK),
                HttpStatus.OK
        );
    }



}
