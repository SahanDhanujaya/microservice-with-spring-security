package com.dhanux.refundservice.service.impl;

import com.dhanux.refundservice.exception.RefundException;
import com.dhanux.refundservice.model.Refund;
import com.dhanux.refundservice.repository.RefundRepository;
import com.dhanux.refundservice.service.RefundService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 18:40
 * @ProjectDetails microservice-with-spring-security-1
 */
@Service
@RequiredArgsConstructor
public class RefundServiceImpl implements RefundService {

    private final RefundRepository refundRepository;

    @Override
    public Refund createRefund(Refund refund) throws RefundException {
        if (refund == null) {
            throw new RefundException("Refund object is null");
        }
        refund.setCreatedAt(LocalDateTime.now());
        refund.setUpdatedAt(LocalDateTime.now());
        return refundRepository.save(refund);
    }

    @Override
    public List<Refund> getAllRefund() throws RefundException {
        return refundRepository.findAll();
    }

    @Override
    public List<Refund> getAllRefundByCashierId(String cashierId) throws RefundException {
        if (refundRepository.findByCashierId(cashierId).isEmpty()) {
            throw new RefundException("No refunds found for the given cashier ID: " + cashierId);
        }
        return refundRepository.findByCashierId(cashierId);
    }

    @Override
    public List<Refund> getAllRefundByBranchId(String branchId) throws RefundException {
        if (refundRepository.findByBranchId(branchId).isEmpty()) {
            throw new RefundException("No refunds found for the given branch ID: " + branchId);
        }
        return refundRepository.findByBranchId(branchId);
    }

    @Override
    public List<Refund> getAllRefundByShiftReportId(String shiftReportId) throws RefundException {
        if (refundRepository.findByShiftReportId(shiftReportId).isEmpty()) {
            throw new RefundException("No refunds found for the given shift report ID: " + shiftReportId);
        }
        return refundRepository.findByShiftReportId(shiftReportId);
    }

    @Override
    public List<Refund> getAllRefundsByCashierIdAndGivenDateAndTimeRange(String cashierId, LocalDateTime fromDateTime, LocalDateTime toDateTime) throws RefundException {
        if (refundRepository.findByCashierIdAndCreatedAtBetween(cashierId, fromDateTime, toDateTime).isEmpty()) {
            throw new RefundException("No refunds found for the given cashier ID and date-time range.");
        }
        return refundRepository.findByCashierIdAndCreatedAtBetween(cashierId, fromDateTime, toDateTime);
    }

    @Override
    public Refund getRefundById(String id) throws RefundException {
        return refundRepository.findById(id).orElseThrow(() -> new RefundException("Refund not found with ID: " + id));
    }

    @Override
    public void deleteRefundById(String id) throws RefundException {
        Refund refund = refundRepository.findById(id).orElseThrow(() -> new RefundException("Refund not found with ID: " + id));
        refundRepository.delete(refund);
    }
}
