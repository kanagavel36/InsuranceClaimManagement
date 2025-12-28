package com.insuranceclaimmanagement.main.dto;

public class UserCreateRequestDto {
    private String userEmail;
    private String userPassword;
    private Integer userTypeId;
    private Boolean isActive = true;
    private UserDetailsDto userDetails;

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    
    public String getUserPassword() { return userPassword; }
    public void setUserPassword(String userPassword) { this.userPassword = userPassword; }
    
    public Integer getUserTypeId() { return userTypeId; }
    public void setUserTypeId(Integer userTypeId) { this.userTypeId = userTypeId; }
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    
    public UserDetailsDto getUserDetails() { return userDetails; }
    public void setUserDetails(UserDetailsDto userDetails) { this.userDetails = userDetails; }
}