package com.dhanux.shiftreportservice.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 20:05
 * @ProjectDetails microservice-with-spring-security-1
 */
@Data
@Document(collection = "shift_reports")
public class ShiftReport {
    @Id
    private String id;
    private LocalDateTime shiftStartTime;
    private LocalDateTime shiftEndTime;
    private Double totalSales;
    private Double totalRefunds;
    private Double netSales;
    private Integer totalOrders;
    private String cashierId;
    private String branchId;
    @Transient
    private List<PaymentSummery> paymentSummaries;
    private List<String> recentOrders;
    private List<String> refunds;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
