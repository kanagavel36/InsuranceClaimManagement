package com.insuranceclaimmanagement.main.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

@Entity
@Table(name = "master_claim_approval_status")
public class MasterClaimApprovalStatusEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "approval_status_id")
    private Integer approvalStatusId;

    @NotBlank
    @Size(max = 50)
    @Column(name = "approval_status_name", nullable = false, unique = true, length = 50)
    private String approvalStatusName;

    @OneToMany(mappedBy = "approvalStatus", fetch = FetchType.LAZY)
    private List<RequestedClaimEntity> claims;

    // Getters & Setters
    public Integer getApprovalStatusId() {
        return approvalStatusId;
    }

    public void setApprovalStatusId(Integer approvalStatusId) {
        this.approvalStatusId = approvalStatusId;
    }

    public String getApprovalStatusName() {
        return approvalStatusName;
    }

    public void setApprovalStatusName(String approvalStatusName) {
        this.approvalStatusName = approvalStatusName;
    }

    public List<RequestedClaimEntity> getClaims() {
        return claims;
    }

    public void setClaims(List<RequestedClaimEntity> claims) {
        this.claims = claims;
    }

    @Override
    public String toString() {
        return "MasterClaimApprovalStatusEntity{" +
                "approvalStatusId=" + approvalStatusId +
                ", approvalStatusName='" + approvalStatusName + '\'' +
                '}';
    }
}
