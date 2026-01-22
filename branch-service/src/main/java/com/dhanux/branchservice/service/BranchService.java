package com.dhanux.branchservice.service;

import java.util.List;
import com.dhanux.branchservice.exception.BranchException;
import com.dhanux.branchservice.model.Branch;

/**
 * @author Dhanujaya(Dhanu)
 * @TimeStamp 23/01/2026 01:22
 * @ProjectDetails microservice-with-spring-security-1
 */
public interface BranchService {
    Branch createBranch(Branch branch) throws BranchException;
    Branch getBranchById(String branchId) throws BranchException;
    Branch updateBranch(String branchId, Branch branch) throws BranchException;
    void deleteBranch(String branchId) throws BranchException;
    List<Branch> getAllBranchesAssociatedWithStore(String storeId) throws BranchException;
}
