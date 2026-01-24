package com.dhanux.shiftreportservice.service.impl;

import com.dhanux.shiftreportservice.exception.ShiftReportException;
import com.dhanux.shiftreportservice.model.ShiftReport;
import com.dhanux.shiftreportservice.repository.ShiftReportRepository;
import com.dhanux.shiftreportservice.service.ShiftReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 20:17
 * @ProjectDetails microservice-with-spring-security-1
 */

@Service
@RequiredArgsConstructor
public class ShiftReportServiceImpl implements ShiftReportService {

    private final ShiftReportRepository shiftReportRepository;

    @Override
    public ShiftReport startShift(ShiftReport shiftReport) throws ShiftReportException {
        if (shiftReport == null) {
            throw new ShiftReportException("Shift report cannot be null");
        }
        shiftReport.setCreatedAt(LocalDateTime.now());
        shiftReport.setUpdatedAt(LocalDateTime.now());
        return shiftReportRepository.save(shiftReport);
    }

    @Override
    public ShiftReport endShift(String shiftId, LocalDateTime shiftEnd) throws ShiftReportException {
        if (shiftReportRepository.existsById(shiftId)) {
            ShiftReport existingShift = shiftReportRepository.findById(shiftId).orElseThrow(() -> new ShiftReportException("Shift report not found"));
            existingShift.setShiftEndTime(shiftEnd);
            existingShift.setUpdatedAt(LocalDateTime.now());
            return shiftReportRepository.save(existingShift);
        } else {
            throw new ShiftReportException("Shift report with id " + shiftId + " does not exist");
        }
    }

    @Override
    public ShiftReport getShiftById(String shiftId) throws ShiftReportException {
        return shiftReportRepository.findById(shiftId)
                .orElseThrow(() -> new ShiftReportException("Shift report with id " + shiftId + " not found"));
    }

    @Override
    public List<ShiftReport> getAllShifts() throws ShiftReportException {
        return shiftReportRepository.findAll();
    }

    @Override
    public List<ShiftReport> getShiftsByBranchId(String branchId) throws ShiftReportException {
        if (branchId == null || branchId.isEmpty()) {
            throw new ShiftReportException("Branch ID cannot be null or empty");
        }
        return shiftReportRepository.findByBranchId(branchId);
    }

    @Override
    public List<ShiftReport> getShiftsByCashierId(String cashierId) throws ShiftReportException {
        if (cashierId == null || cashierId.isEmpty()) {
            throw new ShiftReportException("Cashier ID cannot be null or empty");
        }
        return shiftReportRepository.findByCashierId(cashierId);
    }

    @Override
    public ShiftReport getCurrentShiftProgress(String cashierId) throws ShiftReportException {
        if (cashierId == null || cashierId.isEmpty()) {
            throw new ShiftReportException("Cashier ID cannot be null or empty");
        }
        return shiftReportRepository.findTopByCashierIdAndShiftEndTimeIsNullOrderByShiftStartTimeDesc(cashierId)
                .orElseThrow(() -> new ShiftReportException("No current shift found for cashier ID: " + cashierId));
    }

    @Override
    public ShiftReport getShiftByCashierAndDate(String cashierId, LocalDateTime date) throws ShiftReportException {
        if (cashierId == null || cashierId.isEmpty()) {
            throw new ShiftReportException("Cashier ID cannot be null or empty");
        }
        if (date == null) {
            throw new ShiftReportException("Date cannot be null");
        }
        LocalDateTime startOfDay = date.toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1).minusSeconds(1);
        return shiftReportRepository.findByCashierIdAndShiftStartTimeBetween(cashierId, startOfDay, endOfDay)
                .orElseThrow(() -> new ShiftReportException("No shift found for cashier ID: " + cashierId + " on date: " + date.toLocalDate()));
    }

    @Override
    public void deleteShiftReport(String shiftReportId) throws ShiftReportException {
        if (!shiftReportRepository.existsById(shiftReportId)) {
            throw new ShiftReportException("Shift report is not found with " + shiftReportId);
        }
        ShiftReport shiftReport = shiftReportRepository.findById(shiftReportId).orElseThrow(() ->
                new ShiftReportException("Shift report is not found with " + shiftReportId));
        shiftReportRepository.delete(shiftReport);
    }
}
