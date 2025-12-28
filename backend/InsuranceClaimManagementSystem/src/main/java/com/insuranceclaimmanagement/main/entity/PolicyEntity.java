package com.insuranceclaimmanagement.main.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "policy")
@NamedQuery(name = "PolicyEntity.findActivePolicies", query = "SELECT p FROM PolicyEntity p WHERE p.isActive = true")
public class PolicyEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "policy_id")
	private Integer policyId;

	@NotBlank(message = "Policy name is required")
	@Size(max = 100, message = "Policy name must not exceed 100 characters")
	@Column(name = "policy_name", nullable = false, unique = true, length = 100)
	private String policyName;

	@NotNull(message = "Coverage amount is required")
	@DecimalMin(value = "0.0", inclusive = false, message = "Coverage amount must be greater than 0")
	@Digits(integer = 13, fraction = 2, message = "Coverage amount must have max 13 integer and 2 fraction digits")
	@Column(name = "coverage_amount", nullable = false, precision = 15, scale = 2)
	private BigDecimal coverageAmount;

	@NotNull(message = "Monthly payable amount is required")
	@DecimalMin(value = "0.0", inclusive = false, message = "Monthly payable amount must be greater than 0")
	@Digits(integer = 13, fraction = 2, message = "Monthly payable amount must have max 13 integer and 2 fraction digits")
	@Column(name = "monthly_payable_amount", nullable = false, precision = 15, scale = 2)
	private BigDecimal monthlyPayableAmount;

	@NotNull(message = "Claim activation period is required")
	@Min(value = 1, message = "Claim activation period must be at least 1 month")
	@Max(value = 60, message = "Claim activation period cannot exceed 60 months")
	@Column(name = "claim_activation_period_months", nullable = false)
	private Integer claimActivationPeriodMonths;

	@Size(max = 1000, message = "Policy description must not exceed 1000 characters")
	@Column(name = "policy_description", columnDefinition = "TEXT")
	private String policyDescription;

	@NotNull(message = "Active status is required")
	@Column(name = "is_active", nullable = false)
	private Boolean isActive = true;

	public PolicyEntity() {
	}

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

	@Override
	public String toString() {
		return "PolicyEntity{" + "policyId=" + policyId + ", policyName='" + policyName + '\'' + ", coverageAmount="
				+ coverageAmount + ", monthlyPayableAmount=" + monthlyPayableAmount + ", claimActivationPeriodMonths="
				+ claimActivationPeriodMonths + ", policyDescription='" + policyDescription + '\'' + ", isActive="
				+ isActive + '}';
	}
}