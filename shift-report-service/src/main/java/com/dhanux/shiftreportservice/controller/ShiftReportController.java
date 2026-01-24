package com.dhanux.shiftreportservice.controller;

import java.time.LocalDateTime;
import java.util.List;
import com.dhanux.shiftreportservice.dto.ShiftReportDto;
import com.dhanux.shiftreportservice.exception.ShiftReportException;
import com.dhanux.shiftreportservice.model.ShiftReport;
import com.dhanux.shiftreportservice.response.ShiftReportResponse;
import com.dhanux.shiftreportservice.service.ShiftReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 24/01/2026 22:08
 * @ProjectDetails microservice-with-spring-security-1
 */
@RestController
@RequestMapping("/api/shift-reports")
@RequiredArgsConstructor
public class ShiftReportController {

    private final ShiftReportService shiftReportService;
    private final ModelMapper modelMapper;

    @PostMapping("/start")
    public ResponseEntity<ShiftReportResponse<ShiftReportDto>> createShiftReport(
            @RequestBody @Valid ShiftReportDto shiftReportDto
    ) {
        ShiftReport shiftReport = null;
        try {
            shiftReport = shiftReportService.startShift(modelMapper.map(shiftReportDto, ShiftReport.class));
        } catch (ShiftReportException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.BAD_REQUEST).body(
                    new ShiftReportResponse<>(
                            "Failed to create shift report: " + e.getMessage(),
                            null,
                            org.springframework.http.HttpStatus.BAD_REQUEST
                    )
            );
        }
        return ResponseEntity.status(org.springframework.http.HttpStatus.CREATED).body(
                new ShiftReportResponse<>(
                        "Shift report created successfully",
                        modelMapper.map(shiftReport, ShiftReportDto.class),
                        org.springframework.http.HttpStatus.CREATED
                )
        );
    }

    @GetMapping("/{shiftId}")
    public ResponseEntity<ShiftReportResponse<ShiftReportDto>> getShiftReportById(
            @PathVariable String shiftId
    ) {
        ShiftReport shiftReport = null;
        try {
            shiftReport = shiftReportService.getShiftById(shiftId);
        } catch (ShiftReportException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                    new ShiftReportResponse<>(
                            "Shift report not found: " + e.getMessage(),
                            null,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    )
            );
        }
        return ResponseEntity.ok(
                new ShiftReportResponse<>(
                        "Shift report retrieved successfully",
                        modelMapper.map(shiftReport, ShiftReportDto.class),
                        org.springframework.http.HttpStatus.OK
                )
        );
    }

    @GetMapping
    public ResponseEntity<ShiftReportResponse<List<ShiftReportDto>>> getAllShiftReports() {
        List<ShiftReport> shiftReports = null;
        try {
            shiftReports = shiftReportService.getAllShifts();
        } catch (ShiftReportException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new ShiftReportResponse<>(
                            "Failed to retrieve shift reports: " + e.getMessage(),
                            null,
                            org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR
                    )
            );
        }
        List<ShiftReportDto> shiftReportDtos = shiftReports.stream()
                .map(shiftReport -> modelMapper.map(shiftReport, ShiftReportDto.class))
                .toList();
        return ResponseEntity.ok(
                new ShiftReportResponse<>(
                        "Shift reports retrieved successfully",
                        shiftReportDtos,
                        org.springframework.http.HttpStatus.OK
                )
        );
    }

    @PatchMapping("/end/{shiftId}")
    public ResponseEntity<ShiftReportResponse<ShiftReportDto>> endShift(
            @PathVariable String shiftId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime shiftEndTime
    ) {
        try {
            ShiftReport shiftReport = shiftReportService.endShift(shiftId, shiftEndTime);
            return ResponseEntity.ok(new ShiftReportResponse<>(
                    "Shift ended successfully",
                    modelMapper.map(shiftReport, ShiftReportDto.class),
                    org.springframework.http.HttpStatus.OK
            ));
        } catch (ShiftReportException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.BAD_REQUEST).body(
                    new ShiftReportResponse<>(e.getMessage(), null, org.springframework.http.HttpStatus.BAD_REQUEST)
            );
        }
    }

    @GetMapping("/cashier/{cashierId}")
    public ResponseEntity<ShiftReportResponse<List<ShiftReportDto>>> getShiftsByCashier(@PathVariable String cashierId) {
        try {
            List<ShiftReport> shifts = shiftReportService.getShiftsByCashierId(cashierId);
            List<ShiftReportDto> dtos = shifts.stream()
                    .map(s -> modelMapper.map(s, ShiftReportDto.class)).toList();
            return ResponseEntity.ok(new ShiftReportResponse<>("Cashier shifts retrieved", dtos, org.springframework.http.HttpStatus.OK));
        } catch (ShiftReportException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                    new ShiftReportResponse<>(e.getMessage(), null, org.springframework.http.HttpStatus.NOT_FOUND)
            );
        }
    }

    @GetMapping("/branch/{branchId}")
    public ResponseEntity<ShiftReportResponse<List<ShiftReportDto>>> getShiftsByBranch(@PathVariable String branchId) {
        try {
            List<ShiftReport> shifts = shiftReportService.getShiftsByBranchId(branchId);
            List<ShiftReportDto> dtos = shifts.stream()
                    .map(s -> modelMapper.map(s, ShiftReportDto.class)).toList();
            return ResponseEntity.ok(new ShiftReportResponse<>("Branch shifts retrieved", dtos, org.springframework.http.HttpStatus.OK));
        } catch (ShiftReportException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                    new ShiftReportResponse<>(e.getMessage(), null, org.springframework.http.HttpStatus.NOT_FOUND)
            );
        }
    }

    @GetMapping("/current")
    public ResponseEntity<ShiftReportResponse<ShiftReportDto>> getCurrentShift(@RequestParam String cashierId) {
        try {
            ShiftReport shiftReport = shiftReportService.getCurrentShiftProgress(cashierId);
            return ResponseEntity.ok(new ShiftReportResponse<>(
                    "Current shift retrieved",
                    modelMapper.map(shiftReport, ShiftReportDto.class),
                    org.springframework.http.HttpStatus.OK
            ));
        } catch (ShiftReportException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                    new ShiftReportResponse<>(e.getMessage(), null, org.springframework.http.HttpStatus.NOT_FOUND)
            );
        }
    }

    @GetMapping("/cashier/{cashierId}/by-date")
    public ResponseEntity<ShiftReportResponse<ShiftReportDto>> getShiftByDate(
            @PathVariable String cashierId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime date
    ) {
        try {
            ShiftReport shiftReport = shiftReportService.getShiftByCashierAndDate(cashierId, date);
            return ResponseEntity.ok(new ShiftReportResponse<>(
                    "Shift for date retrieved",
                    modelMapper.map(shiftReport, ShiftReportDto.class),
                    org.springframework.http.HttpStatus.OK
            ));
        } catch (ShiftReportException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                    new ShiftReportResponse<>(e.getMessage(), null, org.springframework.http.HttpStatus.NOT_FOUND)
            );
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ShiftReportResponse<Void>> deleteShiftReport(@PathVariable String id) {
        try {
            shiftReportService.deleteShiftReport(id);
            return ResponseEntity.ok(
                    new ShiftReportResponse<>(
                            "Shift report deleted successfully",
                            null,
                            org.springframework.http.HttpStatus.OK
                    )
            );
        } catch (ShiftReportException e) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(
                    new ShiftReportResponse<>(
                            "Delete failed: " + e.getMessage(),
                            null,
                            org.springframework.http.HttpStatus.NOT_FOUND
                    )
            );
        }
    }


}
