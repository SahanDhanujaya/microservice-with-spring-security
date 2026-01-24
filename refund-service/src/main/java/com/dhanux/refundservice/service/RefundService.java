package com.dhanux.refundservice.service;

import java.time.LocalDateTime;
import java.util.List;
import com.dhanux.refundservice.exception.RefundException;
import com.dhanux.refundservice.model.Refund;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 18:40
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface RefundService {
    Refund createRefund(Refund refund) throws RefundException;
    List<Refund> getAllRefund() throws RefundException;
    List<Refund> getAllRefundByCashierId(String cashierId) throws RefundException;
    List<Refund> getAllRefundByBranchId(String branchId) throws RefundException;
    List<Refund> getAllRefundByShiftReportId(String shiftReportId) throws RefundException;
    List<Refund> getAllRefundsByCashierIdAndGivenDateAndTimeRange(String cashierId, LocalDateTime fromDateTime, LocalDateTime toDateTime) throws RefundException;
    Refund getRefundById(String id) throws RefundException;
    void deleteRefundById(String id) throws RefundException;
}
