package com.dhanux.orderservice.model;

import java.time.LocalDateTime;
import java.util.List;
import com.dhanux.orderservice.method.PaymentType;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 00:14
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
@Document(collection = "orders")
public class Order {
    @Id
    private String id;
    private Double totalAmount;
    private String branchId;
    private String userId;
    private String customerId;
    private PaymentType paymentType;
    private List<String> productIds;
    private LocalDateTime createdAt;

}
