package com.insuranceclaimmanagement.main.dto;

public class UserRoleMappingDto {
    private Integer userRoleMappingId;
    private Integer roleId;
    private Integer userId;
    private Boolean isActive;

    // Getters & Setters
    public Integer getUserRoleMappingId() {
        return userRoleMappingId;
    }

    public void setUserRoleMappingId(Integer userRoleMappingId) {
        this.userRoleMappingId = userRoleMappingId;
    }

    public Integer getRoleId() {
        return roleId;
    }

    public void setRoleId(Integer roleId) {
        this.roleId = roleId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    @Override
    public String toString() {
        return "UserRoleMappingDto{" +
                "userRoleMappingId=" + userRoleMappingId +
                ", roleId=" + roleId +
                ", userId=" + userId +
                ", isActive=" + isActive +
                '}';
    }
}