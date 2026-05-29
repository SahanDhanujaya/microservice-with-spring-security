package com.dhanux.refundservice.repository;

import java.time.LocalDateTime;
import java.util.List;
import com.dhanux.refundservice.model.Refund;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 18:39
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface RefundRepository extends MongoRepository<Refund, String> {
    List<Refund> findByCashierId(String cashierId);
    List<Refund> findByBranchId(String branchId);
    List<Refund> findByShiftReportId(String shiftReportId);
    List<Refund> findByCashierIdAndCreatedAtBetween(String cashierId, LocalDateTime createdAt, LocalDateTime createdAt2);
}
