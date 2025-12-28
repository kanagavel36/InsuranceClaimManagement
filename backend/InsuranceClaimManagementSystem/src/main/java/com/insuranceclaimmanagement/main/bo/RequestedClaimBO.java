package com.insuranceclaimmanagement.main.bo;

import com.insuranceclaimmanagement.main.dao.*;
import com.insuranceclaimmanagement.main.dto.RequestedClaimDto;
import com.insuranceclaimmanagement.main.entity.RequestedClaimEntity;
import com.insuranceclaimmanagement.main.exception.InsuranceClaimException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class RequestedClaimBO {

    @Autowired private IRequestedClaimDAO claimDao;
    @Autowired private IUserDAO usersDao;
    @Autowired private IPolicyDAO policyDao;
    @Autowired private IMasterClaimApprovalStatusDAO statusDao;

    @Transactional(rollbackFor = InsuranceClaimException.class)
    public RequestedClaimDto createClaim(RequestedClaimDto dto) throws InsuranceClaimException {
        if (dto == null) throw new InsuranceClaimException("Claim details required.");
        
        if (dto.getClaimedAmount() == null || dto.getClaimedAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InsuranceClaimException("Please enter a valid claimed amount.");
        }

        RequestedClaimEntity entity = new RequestedClaimEntity();
        entity.setUser(usersDao.findById(dto.getUserId()).orElseThrow(() -> new InsuranceClaimException("User not found")));
        entity.setPolicy(policyDao.findById(dto.getPolicyId()).orElseThrow(() -> new InsuranceClaimException("Policy not found")));
        
        entity.setClaimedAmount(dto.getClaimedAmount());
        entity.setClaimMessage(dto.getClaimMessage());
        entity.setProofDocumentUrl(dto.getProofDocumentUrl());
        
      
        entity.setApprovalStatus(statusDao.findById(1).orElseThrow()); 
        entity.setPaymentVerification(false);
        entity.setFinalAmount(BigDecimal.ZERO);

        return toDto(claimDao.save(entity));
    }

    @Transactional(rollbackFor = InsuranceClaimException.class)
    public RequestedClaimDto verifyByEmployee(Integer claimId, Boolean paymentStatus, Integer statusId, String remarks, Integer employeeId) throws InsuranceClaimException {
        RequestedClaimEntity entity = claimDao.findById(claimId)
                .orElseThrow(() -> new InsuranceClaimException("Claim record not found."));
        
        entity.setPaymentVerification(paymentStatus); 
        entity.setEmployeeRemarks(remarks);
        entity.setVerifiedByUser(usersDao.findById(employeeId).orElseThrow());
        entity.setVerifiedAt(LocalDateTime.now());
        
        if (statusId == 4 && (remarks == null || remarks.trim().isEmpty())) {
            throw new InsuranceClaimException("Rejection reason is mandatory.");
        }

        entity.setApprovalStatus(statusDao.findById(statusId)
                .orElseThrow(() -> new InsuranceClaimException("Invalid Status ID."))); 
        
        return toDto(claimDao.save(entity));
    }

    @Transactional(rollbackFor = InsuranceClaimException.class)
    public RequestedClaimDto approveByAdmin(Integer claimId, BigDecimal amount, Integer statusId, String remarks, Integer adminId) throws InsuranceClaimException {
        RequestedClaimEntity entity = claimDao.findById(claimId)
                .orElseThrow(() -> new InsuranceClaimException("Claim record not found."));

        if (statusId == 3) { 
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new InsuranceClaimException("Final amount is mandatory for approval.");
            }
            entity.setFinalAmount(amount);
        } else if (statusId == 4) { 
            if (remarks == null || remarks.trim().isEmpty()) {
                throw new InsuranceClaimException("Rejection remarks are mandatory.");
            }
            entity.setRejectionReason(remarks);
            entity.setFinalAmount(BigDecimal.ZERO);
        }

        entity.setAdminRemarks(remarks);
        entity.setApprovedByUser(usersDao.findById(adminId).orElseThrow());
        entity.setApprovedAt(LocalDateTime.now());
        
        entity.setApprovalStatus(statusDao.findById(statusId).orElseThrow()); 
        
        return toDto(claimDao.save(entity));
    }

    // Mapping DTO
    private RequestedClaimDto toDto(RequestedClaimEntity entity) {
        RequestedClaimDto dto = new RequestedClaimDto();
        dto.setClaimId(entity.getClaimId());
        dto.setUserId(entity.getUser().getUserId());
        dto.setFullName(entity.getUser().getUserDetails().getFullName());
        dto.setPolicyId(entity.getPolicy().getPolicyId());
        dto.setPolicyName(entity.getPolicy().getPolicyName());
        dto.setClaimedAmount(entity.getClaimedAmount());
        dto.setFinalAmount(entity.getFinalAmount());
        dto.setClaimMessage(entity.getClaimMessage());
        dto.setProofDocumentUrl(entity.getProofDocumentUrl());
        dto.setPaymentVerification(entity.getPaymentVerification());
        dto.setApprovalStatusId(entity.getApprovalStatus().getApprovalStatusId());
        dto.setStatusName(entity.getApprovalStatus().getApprovalStatusName());
        dto.setRequestedAt(entity.getRequestedAt());

        if(entity.getVerifiedByUser() != null) {
            dto.setVerifiedByUserId(entity.getVerifiedByUser().getUserId());
            dto.setVerifiedAt(entity.getVerifiedAt());
            dto.setEmployeeRemarks(entity.getEmployeeRemarks());
        }
        if(entity.getApprovedByUser() != null) {
            dto.setApprovedByUserId(entity.getApprovedByUser().getUserId());
            dto.setApprovedAt(entity.getApprovedAt());
            dto.setAdminRemarks(entity.getAdminRemarks());
            dto.setRejectionReason(entity.getRejectionReason());
        }
        return dto;
    }

    public List<RequestedClaimDto> getClaimsByStatus(Integer statusId) {
        return claimDao.findByApprovalStatus_ApprovalStatusId(statusId).stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<RequestedClaimDto> getClaimsByUserId(Integer userId) {
        return claimDao.findByUser_UserId(userId).stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<RequestedClaimDto> listAllClaims() {
        return claimDao.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }
}