package com.dhanux.productservice.controller;

import java.util.List;
import com.dhanux.productservice.dto.ProductDto;
import com.dhanux.productservice.exception.ProductException;
import com.dhanux.productservice.model.Product;
import com.dhanux.productservice.response.ProductResponse;
import com.dhanux.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 15:44
 * @ProjectDetails microservice-with-spring-security-1
 */
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ModelMapper modelMapper;

    @PostMapping
    @PreAuthorize("hasAnyRole('STORE_MANAGER', 'ADMIN')")
    public ResponseEntity<ProductResponse<ProductDto>> createProduct(
            @RequestBody ProductDto productDto
    ) {
        Product product = null;
        try {
            product = productService.createProduct(modelMapper.map(productDto, Product.class));
        } catch (ProductException e) {
            return ResponseEntity
                    .status(500)
                    .body(
                            new ProductResponse<>(
                                    "Failed to create product",
                                    null,
                                    HttpStatus.INTERNAL_SERVER_ERROR
                            )
                    );
        }
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        new ProductResponse<>(
                                "Product created successfully",
                                modelMapper.map(product, ProductDto.class),
                                HttpStatus.CREATED
                        )
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse<ProductDto>> getProductById(
            @PathVariable String id
    ) {
        Product product = null;
        try {
            product = productService.getProductById(id);
        } catch (ProductException e) {
            return ResponseEntity
                    .status(404)
                    .body(
                            new ProductResponse<>(
                                    "Product not found",
                                    null,
                                    HttpStatus.NOT_FOUND
                            )
                    );
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        new ProductResponse<>(
                                "Product fetched successfully",
                                modelMapper.map(product, ProductDto.class),
                                HttpStatus.OK
                        )
                );
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('STORE_MANAGER', 'ADMIN')")
    public ResponseEntity<ProductResponse<ProductDto>> updateProduct(
            @PathVariable String id,
            @RequestBody ProductDto productDto
    ) {
        Product updatedProduct = null;
        try {
            Product productToUpdate = modelMapper.map(productDto, Product.class);
            productToUpdate.setId(id);
            updatedProduct = productService.updateProduct(productToUpdate);
        } catch (ProductException e) {
            return ResponseEntity
                    .status(404)
                    .body(
                            new ProductResponse<>(
                                    "Product not found",
                                    null,
                                    HttpStatus.NOT_FOUND
                            )
                    );
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        new ProductResponse<>(
                                "Product updated successfully",
                                modelMapper.map(updatedProduct, ProductDto.class),
                                HttpStatus.OK
                        )
                );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('STORE_MANAGER', 'ADMIN')")
    public ResponseEntity<ProductResponse<String>> deleteProduct(
            @PathVariable String id
    ) {
        try {
            productService.deleteProduct(id);
        } catch (ProductException e) {
            return ResponseEntity
                    .status(404)
                    .body(
                            new ProductResponse<>(
                                    "Product not found",
                                    null,
                                    HttpStatus.NOT_FOUND
                            )
                    );
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        new ProductResponse<>(
                                "Product deleted successfully",
                                id,
                                HttpStatus.OK
                        )
                );
    }

    @GetMapping("/store/{storeId}")
    public ResponseEntity<ProductResponse<ProductDto>> getProductByStoreId(
            @PathVariable String storeId
    ) {
        List<Product> product = null;
        try {
            product = productService.getProductByStoreId(storeId);
        } catch (ProductException e) {
            return ResponseEntity
                    .status(404)
                    .body(
                            new ProductResponse<>(
                                    "Product not found for store ID: " + storeId,
                                    null,
                                    HttpStatus.NOT_FOUND
                            )
                    );
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        new ProductResponse<>(
                                "Product fetched successfully for store ID: " + storeId,
                                modelMapper.map(product, ProductDto.class),
                                HttpStatus.OK
                        )
                );
    }

    @GetMapping("/store/{storeId}/search")
    public ResponseEntity<ProductResponse<List<ProductDto>>> searchProducts(
            @PathVariable String storeId,
            @RequestParam(required = false) String q
    ) {
        List<Product> products = null;
        try {
            products = productService.searchProducts(q);
        } catch (ProductException e) {
            return ResponseEntity
                    .status(500)
                    .body(
                            new ProductResponse<>(
                                    "Failed to search products",
                                    null,
                                    HttpStatus.INTERNAL_SERVER_ERROR
                            )
                    );
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        new ProductResponse<>(
                                "Products fetched successfully",
                                products.stream().map(product ->
                                        modelMapper.map(product, ProductDto.class)).toList(),
                                HttpStatus.OK
                        )
                );
    }


}
