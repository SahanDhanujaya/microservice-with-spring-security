package com.dhanux.refundservice.model;

import com.dhanux.refundservice.dto.PaymentType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 18:38
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
@Document(collection = "refunds")
public class Refund {
    @Id
    private String id;
    private String orderId;
    private double amount;
    private String reason;
    private String status;
    @JsonIgnore
    private String shiftReportId;
    private String cashierId;
    private String branchId;
    private PaymentType paymentType;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
