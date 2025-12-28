package com.insuranceclaimmanagement.main.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class PolicyDto {

    public Integer getPolicyId() {
		return policyId;
	}

	public void setPolicyId(Integer policyId) {
		this.policyId = policyId;
	}

	public String getPolicyName() {
		return policyName;
	}

	public void setPolicyName(String policyName) {
		this.policyName = policyName;
	}

	public BigDecimal getCoverageAmount() {
		return coverageAmount;
	}

	public void setCoverageAmount(BigDecimal coverageAmount) {
		this.coverageAmount = coverageAmount;
	}

	public BigDecimal getMonthlyPayableAmount() {
		return monthlyPayableAmount;
	}

	public void setMonthlyPayableAmount(BigDecimal monthlyPayableAmount) {
		this.monthlyPayableAmount = monthlyPayableAmount;
	}

	public Integer getClaimActivationPeriodMonths() {
		return claimActivationPeriodMonths;
	}

	public void setClaimActivationPeriodMonths(Integer claimActivationPeriodMonths) {
		this.claimActivationPeriodMonths = claimActivationPeriodMonths;
	}

	public String getPolicyDescription() {
		return policyDescription;
	}

	public void setPolicyDescription(String policyDescription) {
		this.policyDescription = policyDescription;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	private Integer policyId;

    @NotBlank(message = "Policy name is required")
    @Size(max = 100, message = "Policy name must not exceed 100 characters")
    private String policyName;

    @NotNull(message = "Coverage amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Coverage amount must be greater than 0")
    private BigDecimal coverageAmount;

    @NotNull(message = "Monthly payable amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Monthly payable amount must be greater than 0")
    private BigDecimal monthlyPayableAmount;

    @NotNull(message = "Claim activation period is required")
    @Min(value = 1, message = "Claim activation period must be at least 1 month")
    @Max(value = 60, message = "Claim activation period cannot exceed 60 months")
    private Integer claimActivationPeriodMonths;

    @Size(max = 1000, message = "Policy description must not exceed 1000 characters")
    private String policyDescription;

    @NotNull(message = "Active status is required")
    private Boolean isActive;

    // Getters, Setters, toString() ...
}
