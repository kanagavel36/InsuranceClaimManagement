package com.insuranceclaimmanagement.main.dao;

import java.time.LocalDate;
import java.math.BigDecimal;

public interface IUserFullReportProjection {
    // User IDs & Basic Info
    Integer getUserId();
    String getUserEmail();
    Boolean getUserIsActive();
    Integer getUserTypeId();
    String getUserTypeName();

    // User Details & Master IDs
    String getFullName();
    String getMobileNumber();
    LocalDate getDateOfBirth();
    String getAddressLine();
    String getPanNumber();
    String getAadhaarNumber();
    String getBankAccountNumber();
    String getProfileImageUrl();
    
    Integer getGenderId();
    String getGenderName();
    Integer getCountryId();
    String getCountryName();
    Integer getStateId();
    String getStateName();
    Integer getCityId();
    String getCityName();

    // Policy Info
    Integer getPolicyId();
    String getPolicyName();
    BigDecimal getCoverageAmount();
    BigDecimal getMonthlyPayableAmount();
    Integer getClaimActivationPeriodMonths();
    String getPolicyDescription();

    // Mapping Info
    Integer getUserPolicyMappingId();
    LocalDate getPolicyTakenDate();
    Boolean getMappingIsActive();
}