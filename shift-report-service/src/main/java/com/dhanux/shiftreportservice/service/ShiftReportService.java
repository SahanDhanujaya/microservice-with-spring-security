package com.dhanux.shiftreportservice.service;

import java.time.LocalDateTime;
import java.util.List;

import com.dhanux.shiftreportservice.exception.ShiftReportException;
import com.dhanux.shiftreportservice.model.ShiftReport;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 20:16
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface ShiftReportService {
    ShiftReport startShift(ShiftReport shiftReport) throws ShiftReportException;
    ShiftReport endShift(String shiftId, LocalDateTime shiftEnd) throws ShiftReportException;
    ShiftReport getShiftById(String shiftId) throws ShiftReportException;
    List<ShiftReport> getAllShifts() throws ShiftReportException;
    List<ShiftReport> getShiftsByBranchId(String branchId) throws ShiftReportException;
    List<ShiftReport> getShiftsByCashierId(String cashierId) throws ShiftReportException;
    ShiftReport getCurrentShiftProgress(String cashierId) throws ShiftReportException;
    ShiftReport getShiftByCashierAndDate(String cashierId, LocalDateTime date) throws ShiftReportException;
    void deleteShiftReport(String shiftReportId) throws ShiftReportException;
}
