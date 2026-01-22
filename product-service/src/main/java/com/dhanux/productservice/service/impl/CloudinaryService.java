package com.dhanux.productservice.service.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;
/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 18:45
 * @ProjectDetails microservice-with-spring-security-1
 */

@Service
@RequiredArgsConstructor
public class CloudinaryService {

    private final Cloudinary cloudinary;

    public String uploadImage(MultipartFile file) throws IOException {
        Map uploadResult = cloudinary.uploader().upload(file.getBytes(),
                ObjectUtils.asMap("folder", "products")); // Organized in 'products' folder

        return uploadResult.get("url").toString();
    }
}
