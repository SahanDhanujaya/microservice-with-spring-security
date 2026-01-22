package com.dhanux.productservice.configuration;

import com.cloudinary.Cloudinary;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 22/01/2026 18:40
 * @ProjectDetails microservice-with-spring-security-1
 */
@Configuration
public class CloudinaryConfig {
    @Bean
    public Cloudinary cloudinary() {
        Map<String, String> config = new HashMap<>();
        config.put("cloud_name", "djwav8aen");
        config.put("api_key", "848858357935598");
        config.put("api_secret", "9EnegukIDeCR1pLoN26ihpg1fVk");
        return new Cloudinary(config);
    }
}
