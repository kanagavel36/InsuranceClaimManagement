package com.insuranceclaimmanagement.main.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "requested_claim")
public class RequestedClaimEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "claim_id")
    private Integer claimId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UsersEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "policy_id", nullable = false)
    private PolicyEntity policy;

    @Column(name = "claimed_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal claimedAmount; // கஸ்டமர் கேட்கும் தொகை

    @Column(name = "final_amount", precision = 15, scale = 2)
    private BigDecimal finalAmount; // அட்மின் அப்ரூவ் செய்யும் தொகை

    @Column(name = "claim_message", columnDefinition = "TEXT")
    private String claimMessage;

    @Column(name = "proof_document_url", columnDefinition = "TEXT")
    private String proofDocumentUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status_id", nullable = false)
    private MasterClaimApprovalStatusEntity approvalStatus;

    @Column(name = "is_payment_verified")
    private Boolean paymentVerification = false;

    @Column(name = "requested_at", nullable = false, updatable = false)
    private LocalDateTime requestedAt;

    // --- 🕵️ Staff Verification Info ---
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "verified_by")
    private UsersEntity verifiedByUser;

    @Column(name = "verified_at")
    private LocalDateTime verifiedAt;

    @Column(name = "employee_remarks", columnDefinition = "TEXT")
    private String employeeRemarks;

    // --- 👑 Admin Approval Info ---
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approved_by")
    private UsersEntity approvedByUser;

    @Column(name = "approved_at")
    private LocalDateTime approvedAt;

    @Column(name = "admin_remarks", columnDefinition = "TEXT")
    private String adminRemarks;

    @Column(name = "rejection_reason", columnDefinition = "TEXT")
    private String rejectionReason;

    @PrePersist
    protected void onCreate() {
        requestedAt = LocalDateTime.now();
    }

    // --- Getters & Setters ---

    public Integer getClaimId() { return claimId; }
    public void setClaimId(Integer claimId) { this.claimId = claimId; }

    public UsersEntity getUser() { return user; }
    public void setUser(UsersEntity user) { this.user = user; }

    public PolicyEntity getPolicy() { return policy; }
    public void setPolicy(PolicyEntity policy) { this.policy = policy; }

    public BigDecimal getClaimedAmount() { return claimedAmount; }
    public void setClaimedAmount(BigDecimal claimedAmount) { this.claimedAmount = claimedAmount; }

    public BigDecimal getFinalAmount() { return finalAmount; }
    public void setFinalAmount(BigDecimal finalAmount) { this.finalAmount = finalAmount; }

    public String getClaimMessage() { return claimMessage; }
    public void setClaimMessage(String claimMessage) { this.claimMessage = claimMessage; }

    public String getProofDocumentUrl() { return proofDocumentUrl; }
    public void setProofDocumentUrl(String proofDocumentUrl) { this.proofDocumentUrl = proofDocumentUrl; }

    public MasterClaimApprovalStatusEntity getApprovalStatus() { return approvalStatus; }
    public void setApprovalStatus(MasterClaimApprovalStatusEntity approvalStatus) { this.approvalStatus = approvalStatus; }

    public Boolean getPaymentVerification() { return paymentVerification; }
    public void setPaymentVerification(Boolean paymentVerification) { this.paymentVerification = paymentVerification; }

    public LocalDateTime getRequestedAt() { return requestedAt; }
    public void setRequestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; }

    public UsersEntity getVerifiedByUser() { return verifiedByUser; }
    public void setVerifiedByUser(UsersEntity verifiedByUser) { this.verifiedByUser = verifiedByUser; }

    public LocalDateTime getVerifiedAt() { return verifiedAt; }
    public void setVerifiedAt(LocalDateTime verifiedAt) { this.verifiedAt = verifiedAt; }

    public String getEmployeeRemarks() { return employeeRemarks; }
    public void setEmployeeRemarks(String employeeRemarks) { this.employeeRemarks = employeeRemarks; }

    public UsersEntity getApprovedByUser() { return approvedByUser; }
    public void setApprovedByUser(UsersEntity approvedByUser) { this.approvedByUser = approvedByUser; }

    public LocalDateTime getApprovedAt() { return approvedAt; }
    public void setApprovedAt(LocalDateTime approvedAt) { this.approvedAt = approvedAt; }

    public String getAdminRemarks() { return adminRemarks; }
    public void setAdminRemarks(String adminRemarks) { this.adminRemarks = adminRemarks; }

    public String getRejectionReason() { return rejectionReason; }
    public void setRejectionReason(String rejectionReason) { this.rejectionReason = rejectionReason; }
}