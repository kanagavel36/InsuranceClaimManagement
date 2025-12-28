package com.insuranceclaimmanagement.main.dto;

import java.time.LocalDateTime;

public class UsersDto {
    private Integer userId;
    private String userEmail;
    private String userPassword;
    private Integer userTypeId;
    private Boolean isActive;
    private Integer createdByUserId;
    private LocalDateTime createdAt;
    private Integer updatedByUserId;
    private LocalDateTime updatedAt;
    private UserDetailsDto userDetails; 

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public Integer getUserTypeId() {
        return userTypeId;
    }

    public void setUserTypeId(Integer userTypeId) {
        this.userTypeId = userTypeId;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public Integer getCreatedByUserId() {
        return createdByUserId;
    }

    public void setCreatedByUserId(Integer createdByUserId) {
        this.createdByUserId = createdByUserId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getUpdatedByUserId() {
        return updatedByUserId;
    }

    public void setUpdatedByUserId(Integer updatedByUserId) {
        this.updatedByUserId = updatedByUserId;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public UserDetailsDto getUserDetails() {
        return userDetails;
    }

    public void setUserDetails(UserDetailsDto userDetails) {
        this.userDetails = userDetails;
    }

    @Override
    public String toString() {
        return "UsersDto{" +
                "userId=" + userId +
                ", userEmail='" + userEmail + '\'' +
                ", userTypeId=" + userTypeId +
                ", isActive=" + isActive +
                ", createdByUserId=" + createdByUserId +
                ", createdAt=" + createdAt +
                ", updatedByUserId=" + updatedByUserId +
                ", updatedAt=" + updatedAt +
                ", userDetails=" + userDetails +
                '}';
    }
}