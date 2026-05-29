package com.dhanux.shiftreportservice.dto;

import java.util.List;

import com.dhanux.shiftreportservice.model.PaymentSummery;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 18:37
 * @ProjectDetails microservice-with-spring-security-1
 */

@Data
public class ShiftReportDto {
    private String id;
    private LocalDateTime shiftStartTime;
    private LocalDateTime shiftEndTime;
    private Double totalSales;
    private Double totalRefunds;
    private Double netSales;
    private Integer totalOrders;
    private String cashierId;
    private String branchId;
    private List<PaymentSummery> paymentSummaries;
    private List<String> recentOrders;
    private List<String> refunds;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
