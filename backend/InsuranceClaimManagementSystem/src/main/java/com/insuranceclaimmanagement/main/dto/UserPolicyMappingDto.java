package com.insuranceclaimmanagement.main.dto;

import java.time.LocalDate;

public class UserPolicyMappingDto {
    private Integer userPolicyMappingId;
    private Integer policyId;
    private Integer userId;
    private LocalDate policyTakenDate;
    private Boolean isActive;


    public Integer getUserPolicyMappingId() {
        return userPolicyMappingId;
    }

    public void setUserPolicyMappingId(Integer userPolicyMappingId) {
        this.userPolicyMappingId = userPolicyMappingId;
    }

    public Integer getPolicyId() {
        return policyId;
    }

    public void setPolicyId(Integer policyId) {
        this.policyId = policyId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public LocalDate getPolicyTakenDate() {
        return policyTakenDate;
    }

    public void setPolicyTakenDate(LocalDate policyTakenDate) {
        this.policyTakenDate = policyTakenDate;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    @Override
    public String toString() {
        return "UserPolicyMappingDto{" +
                "userPolicyMappingId=" + userPolicyMappingId +
                ", policyId=" + policyId +
                ", userId=" + userId +
                ", policyTakenDate=" + policyTakenDate +
                ", isActive=" + isActive +
                '}';
    }
}