package com.dhanux.branchservice.controller;

import com.dhanux.branchservice.dto.BranchDto;
import com.dhanux.branchservice.exception.BranchException;
import com.dhanux.branchservice.model.Branch;
import com.dhanux.branchservice.response.BranchResponse;
import com.dhanux.branchservice.service.BranchService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 01:32
 * @ProjectDetails microservice-with-spring-security-1
 */
@RestController
@RequestMapping("/api/branches")
@RequiredArgsConstructor
public class BranchController {

    private final BranchService branchService;
    private final ModelMapper modelMapper;

    @PostMapping
    @PreAuthorize("hasRole('BRANCH_MANAGER')")
    public ResponseEntity<BranchDto> createBranch(
            @RequestBody BranchDto branchDto)
    {
        Branch createdBranch = null;
        try {
            createdBranch = branchService.createBranch(
                    modelMapper.map(branchDto, Branch.class)
            );
        } catch (BranchException e) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(201).body(
                new BranchResponse<>("Branch created successfully",
                        modelMapper.map(createdBranch, BranchDto.class),
                        HttpStatus.CREATED
                ).getStore()
        );
    }

    @GetMapping("/{branchId}")
    @PreAuthorize("hasRole('BRANCH_MANAGER')")
    public ResponseEntity<BranchDto> getBranchById(
            @PathVariable String branchId)
    {
        Branch branch = null;
        try {
            branch = branchService.getBranchById(branchId);
        } catch (BranchException e) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(
                new BranchResponse<>("Branch fetched successfully",
                        modelMapper.map(branch, BranchDto.class),
                        HttpStatus.OK
                ).getStore()
        );
    }

    @GetMapping("/store/{storeId}")
    @PreAuthorize("hasRole('BRANCH_MANAGER')")
    public ResponseEntity<java.util.List<BranchDto>> getAllBranchesByStoreId(
            @PathVariable String storeId)
    {
        java.util.List<Branch> branches = null;
        try {
            branches = branchService.getAllBranchesAssociatedWithStore(storeId);
        } catch (BranchException e) {
            return ResponseEntity.badRequest().build();
        }
        java.util.List<BranchDto> branchDtos = branches.stream()
                .map(branch -> modelMapper.map(branch, BranchDto.class))
                .toList();
        return ResponseEntity.ok(branchDtos);
    }

    @PutMapping("/{branchId}")
    @PreAuthorize("hasRole('BRANCH_MANAGER')")
    public ResponseEntity<BranchDto> updateBranch(
            @PathVariable String branchId,
            @RequestBody BranchDto branchDto)
    {
        Branch updatedBranch = null;
        try {
            updatedBranch = branchService.updateBranch(
                    branchId,
                    modelMapper.map(branchDto, Branch.class)
            );
        } catch (BranchException e) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(
                new BranchResponse<>("Branch updated successfully",
                        modelMapper.map(updatedBranch, BranchDto.class),
                        HttpStatus.OK
                ).getStore()
        );
    }

    @DeleteMapping("/{branchId}")
    @PreAuthorize("hasRole('BRANCH_MANAGER')")
    public ResponseEntity<BranchResponse<BranchDto>> deleteBranch(
            @PathVariable String branchId)
    {
        try {
            branchService.deleteBranch(branchId);
        } catch (BranchException e) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(201).body(
                new BranchResponse<>("Branch deleted successfully",
                        null,
                        HttpStatus.OK
                )
        );
    }
}
