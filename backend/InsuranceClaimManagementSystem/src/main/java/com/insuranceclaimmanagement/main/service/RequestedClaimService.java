package com.insuranceclaimmanagement.main.service;

import java.math.BigDecimal;
import java.util.List;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.insuranceclaimmanagement.main.bo.RequestedClaimBO;
import com.insuranceclaimmanagement.main.dto.RequestedClaimDto;
import com.insuranceclaimmanagement.main.exception.InsuranceClaimException;

@Component
public class RequestedClaimService {

    private static final Logger logger = LoggerFactory.getLogger(RequestedClaimService.class);

    @Autowired
    private RequestedClaimBO requestedClaimBO;

    // Submit
    public RequestedClaimDto submitClaim(RequestedClaimDto dto) throws InsuranceClaimException {
        logger.info("Submitting claim for User: {} | Amount: {}", dto.getUserId(), dto.getClaimedAmount());
        try {
            RequestedClaimDto saved = requestedClaimBO.createClaim(dto);
            logger.info("Submitted: Claim ID {}", saved.getClaimId());
            return saved;
        } catch (InsuranceClaimException e) {
            logger.error("Submit failed: {}", e.getMessage());
            throw e;
        }
    }

    // Verify (Updated with Remarks and Employee ID)
    public RequestedClaimDto verifyClaim(Integer claimId, Boolean paymentStatus, Integer statusId, String remarks, Integer employeeId) throws InsuranceClaimException {
        logger.info("Verifying ID: {} | By Employee: {} | Status: {}", claimId, employeeId, statusId);
        try {
            RequestedClaimDto verified = requestedClaimBO.verifyByEmployee(claimId, paymentStatus, statusId, remarks, employeeId);
            logger.info("Verified successfully: Claim ID {}", claimId);
            return verified;
        } catch (InsuranceClaimException e) {
            logger.error("Verify failed: {}", e.getMessage());
            throw e;
        }
    }

    // Approve (Updated with Remarks and Admin ID)
    public RequestedClaimDto approveClaim(Integer claimId, BigDecimal amount, Integer statusId, String remarks, Integer adminId) throws InsuranceClaimException {
        logger.info("Decision for ID: {} | By Admin: {} | Status: {} | Amount: {}", claimId, adminId, statusId, amount);
        try {
            RequestedClaimDto approved = requestedClaimBO.approveByAdmin(claimId, amount, statusId, remarks, adminId);
            logger.info("Decision processed: Claim ID {}", claimId);
            return approved;
        } catch (InsuranceClaimException e) {
            logger.error("Decision failed: {}", e.getMessage());
            throw e;
        }
    }

    // ListAll
    public List<RequestedClaimDto> listAllClaims() throws InsuranceClaimException {
        logger.info("Listing all claims...");
        try {
            List<RequestedClaimDto> list = requestedClaimBO.listAllClaims();
            logger.info("Total claims found: {}", list.size());
            return list;
        } catch (Exception e) {
            logger.error("ListAll failed: {}", e.getMessage());
            throw new InsuranceClaimException("Failed to list all claims.");
        }
    }

    // ByStatus
    public List<RequestedClaimDto> getClaimsByStatus(Integer statusId) throws InsuranceClaimException {
        logger.info("Listing by status: {}", statusId);
        try {
            List<RequestedClaimDto> list = requestedClaimBO.getClaimsByStatus(statusId);
            logger.info("Found {} claims for status {}", list.size(), statusId);
            return list;
        } catch (Exception e) {
            logger.error("Status search failed: {}", e.getMessage());
            throw new InsuranceClaimException("Failed to retrieve by status.");
        }
    }

    // ByUser
    public List<RequestedClaimDto> getClaimsByUserId(Integer userId) throws InsuranceClaimException {
        logger.info("Listing claims for User: {}", userId);
        try {
            List<RequestedClaimDto> list = requestedClaimBO.getClaimsByUserId(userId);
            logger.info("User {} has {} claims", userId, list.size());
            return list;
        } catch (Exception e) {
            logger.error("User search failed: {}", e.getMessage());
            throw new InsuranceClaimException("Failed to retrieve user claims.");
        }
    }
}