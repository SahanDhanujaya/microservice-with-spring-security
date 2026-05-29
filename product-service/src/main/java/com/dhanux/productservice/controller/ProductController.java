package com.dhanux.productservice.controller;

import java.io.IOException;
import java.util.List;
import com.dhanux.productservice.dto.ProductDto;
import com.dhanux.productservice.exception.ProductException;
import com.dhanux.productservice.model.Product;
import com.dhanux.productservice.response.ProductResponse;
import com.dhanux.productservice.service.ProductService;
import com.dhanux.productservice.service.impl.CloudinaryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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
    private final CloudinaryService cloudinaryService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('STORE_MANAGER', 'ADMIN')")
    public ResponseEntity<ProductResponse<ProductDto>> createProduct(
            @RequestPart("product") @Valid ProductDto productDto,
            @RequestPart("image") MultipartFile image
    ) {
        try {
            // 1. Upload image to Cloudinary first
            String imageUrl = cloudinaryService.uploadImage(image);

            // 2. Map DTO to Model and set the new Image URL
            Product product = modelMapper.map(productDto, Product.class);
            product.setImageUrl(imageUrl);

            // 3. Save the product with the Cloudinary link
            Product savedProduct = productService.createProduct(product);

            return ResponseEntity.status(HttpStatus.CREATED).body(
                    new ProductResponse<>(
                            "Product created successfully with image",
                            modelMapper.map(savedProduct, ProductDto.class),
                            HttpStatus.CREATED
                    )
            );

        } catch (IOException | ProductException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new ProductResponse<>(
                            "Failed to create product: " + e.getMessage(),
                            null,
                            HttpStatus.INTERNAL_SERVER_ERROR
                    )
            );
        }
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
            @RequestPart ("product") @Valid ProductDto productDto,
            @RequestPart (value = "image", required = false) MultipartFile image
    ) {
        Product updatedProduct = null;
        try {
            // If a new image is provided, upload it to Cloudinary
            if (image != null && !image.isEmpty()) {
                String imageUrl = cloudinaryService.uploadImage(image);
                productDto.setImageUrl(imageUrl);
            }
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
        } catch (IOException e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(
                            new ProductResponse<>(
                                    "Failed to upload image",
                                    null,
                                    HttpStatus.INTERNAL_SERVER_ERROR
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
    public ResponseEntity<ProductResponse<List<ProductDto>>> getProductByStoreId(
            @PathVariable String storeId
    ) {
        try {
            List<Product> products = productService.getProductByStoreId(storeId);

            List<ProductDto> productDtos = products.stream()
                    .map(product -> modelMapper.map(product, ProductDto.class))
                    .toList();

            return ResponseEntity.ok(
                    new ProductResponse<>(
                            "Products fetched successfully for store ID: " + storeId,
                            productDtos,
                            HttpStatus.OK
                    )
            );

        } catch (ProductException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(
                            new ProductResponse<>(
                                    e.getMessage(),
                                    null,
                                    HttpStatus.NOT_FOUND
                            )
                    );
        }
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
