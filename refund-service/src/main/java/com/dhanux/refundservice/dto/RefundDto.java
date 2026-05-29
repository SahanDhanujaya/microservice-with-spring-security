package com.dhanux.refundservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 18:37
 * @ProjectDetails microservice-with-spring-security-1
 */

@Data
public class RefundDto {
    private String id;
    private String orderId;
    private double amount;
    private String reason;
    private String status;
    private String shiftReportId;
    private String cashierId;
    private String branchId;
    private PaymentType paymentType;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
