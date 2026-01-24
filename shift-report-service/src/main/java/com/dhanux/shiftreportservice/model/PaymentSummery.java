package com.dhanux.shiftreportservice.model;

import com.dhanux.shiftreportservice.dto.PaymentType;
import lombok.Data;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 20:03
 * @ProjectDetails microservice-with-spring-security-1
 */

@Data
public class PaymentSummery {
    private PaymentType paymentType;
    private Double totalAmount;
    private Integer transactionCount;
    private Double percentage;
}
