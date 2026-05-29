package com.dhanux.refundservice.controller;

import java.time.LocalDateTime;
import java.util.List;
import com.dhanux.refundservice.dto.RefundDto;
import com.dhanux.refundservice.exception.RefundException;
import com.dhanux.refundservice.model.Refund;
import com.dhanux.refundservice.response.RefundResponse;
import com.dhanux.refundservice.service.RefundService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 18:42
 * @ProjectDetails microservice-with-spring-security-1
 */

@RestController
@RequestMapping("/api/refunds")
@RequiredArgsConstructor
public class RefundController {

    private final RefundService refundService;
    private final ModelMapper modelMapper;

    @PostMapping
    public ResponseEntity<RefundResponse<RefundDto>> createRefund(
            @RequestBody RefundDto refundDto
    )
    {
        Refund createdRefund = null;
        try {
            createdRefund = refundService.createRefund(modelMapper.map(refundDto, Refund.class));
        } catch (RefundException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.BAD_REQUEST).body(
                    new RefundResponse<>(
                            e.getMessage(),
                            null,
                            org.springframework.http.HttpStatus.BAD_REQUEST
                    )
            );
        }
        RefundResponse<RefundDto> response = new RefundResponse<>(
                "Refund created successfully",
                modelMapper.map(createdRefund, RefundDto.class),
                org.springframework.http.HttpStatus.CREATED
        );
        return new ResponseEntity<>(response, org.springframework.http.HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<RefundResponse<List<RefundDto>>> getAllRefund() {
        List<Refund> refunds = null;
        try {
            refunds = refundService.getAllRefund();
        } catch (RefundException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                    new RefundResponse<>(
                            e.getMessage(),
                            null,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    )
            );
        }
        return ResponseEntity.status(org.springframework.http.HttpStatus.OK).body(
                new RefundResponse<>(
                        "Refunds fetched successfully",
                        refunds.stream()
                                .map(refund -> modelMapper.map(refund, RefundDto.class)).toList(),
                        org.springframework.http.HttpStatus.OK
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<RefundResponse<RefundDto>> getRefundById(
            @PathVariable String id
    ) {
        Refund refund = null;
        try {
            refund = refundService.getRefundById(id);
        } catch (RefundException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                    new RefundResponse<>(
                            e.getMessage(),
                            null,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    )
            );
        }
        RefundResponse<RefundDto> response = new RefundResponse<>(
                "Refund fetched successfully",
                modelMapper.map(refund, RefundDto.class),
                org.springframework.http.HttpStatus.OK
        );
        return new ResponseEntity<>(response, org.springframework.http.HttpStatus.OK);
    }

    @GetMapping("/cashier/{cashierId}")
    public ResponseEntity<RefundResponse<List<RefundDto>>> getAllRefundByCashierId(
            @PathVariable String cashierId
    ) {
        List<Refund> refunds = null;
        try {
            refunds = refundService.getAllRefundByCashierId(cashierId);
        } catch (RefundException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                    new RefundResponse<>(
                            e.getMessage(),
                            null,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    )
            );
        }
        return ResponseEntity.status(org.springframework.http.HttpStatus.OK).body(
                new RefundResponse<>(
                        "Refunds fetched successfully",
                        refunds.stream()
                                .map(refund -> modelMapper.map(refund, RefundDto.class)).toList(),
                        org.springframework.http.HttpStatus.OK
                )
        );
    }

    @GetMapping("/branch/{branchId}")
    public ResponseEntity<RefundResponse<List<RefundDto>>> getAllRefundByBranchId(
            @PathVariable String branchId
    ) {
        List<Refund> refunds = null;
        try {
            refunds = refundService.getAllRefundByBranchId(branchId);
        } catch (RefundException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                    new RefundResponse<>(
                            e.getMessage(),
                            null,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    )
            );
        }
        return ResponseEntity.status(org.springframework.http.HttpStatus.OK).body(
                new RefundResponse<>(
                        "Refunds fetched successfully",
                        refunds.stream()
                                .map(refund -> modelMapper.map(refund, RefundDto.class)).toList(),
                        org.springframework.http.HttpStatus.OK
                )
        );
    }

    @GetMapping("/shift-report/{shiftReportId}")
    public ResponseEntity<RefundResponse<List<RefundDto>>> getAllRefundByShiftReportId(
            @PathVariable String shiftReportId
    ) {
        List<Refund> refunds = null;
        try {
            refunds = refundService.getAllRefundByShiftReportId(shiftReportId);
        } catch (RefundException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                    new RefundResponse<>(
                            e.getMessage(),
                            null,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    )
            );
        }
        return ResponseEntity.status(org.springframework.http.HttpStatus.OK).body(
                new RefundResponse<>(
                        "Refunds fetched successfully",
                        refunds.stream()
                                .map(refund -> modelMapper.map(refund, RefundDto.class)).toList(),
                        org.springframework.http.HttpStatus.OK
                )
        );
    }

    @GetMapping("/cashier/{cashierId}/date-range")
    public ResponseEntity<RefundResponse<List<RefundDto>>> getAllRefundsByCashierIdAndGivenDateAndTimeRange(
            @PathVariable String cashierId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromDateTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toDateTime
    ) {
        List<Refund> refunds = null;
        try {
            refunds = refundService.getAllRefundsByCashierIdAndGivenDateAndTimeRange(cashierId, fromDateTime, toDateTime);
        } catch (RefundException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                    new RefundResponse<>(
                            e.getMessage(),
                            null,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    )
            );
        }
        return ResponseEntity.status(org.springframework.http.HttpStatus.OK).body(
                new RefundResponse<>(
                        "Refunds fetched successfully",
                        refunds.stream()
                                .map(refund -> modelMapper.map(refund, RefundDto.class)).toList(),
                        org.springframework.http.HttpStatus.OK
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<RefundResponse<Void>> deleteRefundById(
            @PathVariable String id
    ) {
        try {
            refundService.deleteRefundById(id);
        } catch (RefundException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                    new RefundResponse<>(
                            e.getMessage(),
                            null,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    )
            );
        }
        return ResponseEntity.status(org.springframework.http.HttpStatus.OK).body(
                new RefundResponse<>(
                        "Refund deleted successfully",
                        null,
                        org.springframework.http.HttpStatus.OK
                )
        );
    }

}
