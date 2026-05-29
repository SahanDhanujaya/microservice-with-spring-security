package com.dhanux.branchservice.service.impl;

import com.dhanux.branchservice.exception.BranchException;
import com.dhanux.branchservice.model.Branch;
import com.dhanux.branchservice.repository.BranchRepository;
import com.dhanux.branchservice.service.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 01:21
 * @ProjectDetails microservice-with-spring-security-1
 */
@Service
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;

    @Override
    public Branch createBranch(Branch branch) throws BranchException {
        if (branch == null) {
            throw new BranchException("Branch details cannot be null");
        }
        return branchRepository.save(branch);
    }

    @Override
    public Branch getBranchById(String branchId) throws BranchException {
        return branchRepository.findById(branchId)
                .orElseThrow(() -> new BranchException("Branch not found with id: " + branchId));
    }

    @Override
    public Branch updateBranch(String branchId, Branch branch) throws BranchException {
        branchRepository.findById(branchId)
                .orElseThrow(() -> new BranchException("Branch not found with id: " + branchId));
        branch.setId(branchId);
        branch.setUpdatedAt(LocalDateTime.now());
        return branchRepository.save(branch);
    }

    @Override
    public void deleteBranch(String branchId) throws BranchException {
        Branch existingBranch = branchRepository.findById(branchId)
                .orElseThrow(() -> new BranchException("Branch not found with id: " + branchId));
        branchRepository.delete(existingBranch);
    }

    @Override
    public List<Branch> getAllBranchesAssociatedWithStore(String storeId) throws BranchException {
        if (storeId == null || storeId.isEmpty()) {
            throw new BranchException("Store ID cannot be null or empty");
        }
        return branchRepository.findByStoreId(storeId).stream()
                .filter(branch -> storeId.equals(branch.getStoreId()))
                .toList();
    }
}
