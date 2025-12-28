package com.insuranceclaimmanagement.main.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RequestedClaimDto {

    private Integer claimId;
    private Integer userId;
    private String fullName; 
    private Integer policyId;
    private String policyName;
    
    private BigDecimal claimedAmount;   
    private BigDecimal finalAmount;     
    
    private String claimMessage;
    private String proofDocumentUrl;
    private Boolean paymentVerification;
    private Integer approvalStatusId;
    private String statusName; 
    private LocalDateTime requestedAt;


    private Integer verifiedByUserId;
    private LocalDateTime verifiedAt;
    private String employeeRemarks;

    private Integer approvedByUserId;
    private LocalDateTime approvedAt;
    private String adminRemarks;
    private String rejectionReason;

    // --- Getters and Setters ---

    public Integer getClaimId() { return claimId; }
    public void setClaimId(Integer claimId) { this.claimId = claimId; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public Integer getPolicyId() { return policyId; }
    public void setPolicyId(Integer policyId) { this.policyId = policyId; }

    public String getPolicyName() { return policyName; }
    public void setPolicyName(String policyName) { this.policyName = policyName; }

    public BigDecimal getClaimedAmount() { return claimedAmount; }
    public void setClaimedAmount(BigDecimal claimedAmount) { this.claimedAmount = claimedAmount; }

    public BigDecimal getFinalAmount() { return finalAmount; }
    public void setFinalAmount(BigDecimal finalAmount) { this.finalAmount = finalAmount; }

    public String getClaimMessage() { return claimMessage; }
    public void setClaimMessage(String claimMessage) { this.claimMessage = claimMessage; }

    public String getProofDocumentUrl() { return proofDocumentUrl; }
    public void setProofDocumentUrl(String proofDocumentUrl) { this.proofDocumentUrl = proofDocumentUrl; }

    public Boolean getPaymentVerification() { return paymentVerification; }
    public void setPaymentVerification(Boolean paymentVerification) { this.paymentVerification = paymentVerification; }

    public Integer getApprovalStatusId() { return approvalStatusId; }
    public void setApprovalStatusId(Integer approvalStatusId) { this.approvalStatusId = approvalStatusId; }

    public String getStatusName() { return statusName; }
    public void setStatusName(String statusName) { this.statusName = statusName; }

    public LocalDateTime getRequestedAt() { return requestedAt; }
    public void setRequestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; }

    public Integer getVerifiedByUserId() { return verifiedByUserId; }
    public void setVerifiedByUserId(Integer verifiedByUserId) { this.verifiedByUserId = verifiedByUserId; }

    public LocalDateTime getVerifiedAt() { return verifiedAt; }
    public void setVerifiedAt(LocalDateTime verifiedAt) { this.verifiedAt = verifiedAt; }

    public String getEmployeeRemarks() { return employeeRemarks; }
    public void setEmployeeRemarks(String employeeRemarks) { this.employeeRemarks = employeeRemarks; }

    public Integer getApprovedByUserId() { return approvedByUserId; }
    public void setApprovedByUserId(Integer approvedByUserId) { this.approvedByUserId = approvedByUserId; }

    public LocalDateTime getApprovedAt() { return approvedAt; }
    public void setApprovedAt(LocalDateTime approvedAt) { this.approvedAt = approvedAt; }

    public String getAdminRemarks() { return adminRemarks; }
    public void setAdminRemarks(String adminRemarks) { this.adminRemarks = adminRemarks; }

    public String getRejectionReason() { return rejectionReason; }
    public void setRejectionReason(String rejectionReason) { this.rejectionReason = rejectionReason; }
}