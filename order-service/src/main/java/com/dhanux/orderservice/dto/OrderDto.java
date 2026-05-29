package com.dhanux.orderservice.dto;

import com.dhanux.orderservice.method.PaymentType;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 00:13
 * @ProjectDetails microservice-with-spring-security-1
 */

@Data
public class OrderDto {
    private String id;
    private Double totalAmount;
    private String branchId;
    private String userId;
    private String customerId;
    private PaymentType paymentType;
    private List<String> productIds;
    private LocalDateTime createdAt;
}
