package com.insuranceclaimmanagement.main.dto;

public class MasterClaimApprovalStatusDto {
    private Integer approvalStatusId;
    private String approvalStatusName;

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

    @Override
    public String toString() {
        return "MasterClaimApprovalStatusDto{" +
                "approvalStatusId=" + approvalStatusId +
                ", approvalStatusName='" + approvalStatusName + '\'' +
                '}';
    }
}