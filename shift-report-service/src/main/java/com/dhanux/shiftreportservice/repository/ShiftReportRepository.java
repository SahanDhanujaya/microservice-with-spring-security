package com.dhanux.shiftreportservice.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.dhanux.shiftreportservice.exception.ShiftReportException;
import com.dhanux.shiftreportservice.model.ShiftReport;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 20:15
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface ShiftReportRepository extends MongoRepository<ShiftReport, String> {
    List<ShiftReport> findByCashierId(String cashierId) throws ShiftReportException;
    List<ShiftReport> findByBranchId(String branchId) throws ShiftReportException;
    Optional<ShiftReport> findTopByCashierIdAndShiftEndTimeIsNullOrderByShiftStartTimeDesc(String cashierId);
    Optional<ShiftReport> findByCashierIdAndShiftStartTimeBetween(String cashierId, LocalDateTime startTime, LocalDateTime endTime) throws ShiftReportException;
}
