package com.insuranceclaimmanagement.main.bo;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.insuranceclaimmanagement.main.dao.IPolicyDAO;
import com.insuranceclaimmanagement.main.dao.IPolicySummaryProjection;
import com.insuranceclaimmanagement.main.dto.PolicyDto;
import com.insuranceclaimmanagement.main.entity.PolicyEntity;
import com.insuranceclaimmanagement.main.exception.InsuranceClaimException;

@Component
public class PolicyBO {

	@Autowired
	private IPolicyDAO policyDao;

	// Validations
	private void validatePolicy(PolicyDto dto) throws InsuranceClaimException {
		if (dto.getPolicyName() == null || dto.getPolicyName().trim().isEmpty()) {
			throw new InsuranceClaimException("Policy name is mandatory.");
		}

		// Name: Only letters and spaces
		if (!dto.getPolicyName().matches("^[a-zA-Z\\s]+$")) {
			throw new InsuranceClaimException("Policy name should contain only letters.");
		}

		// Coverage Amount Validation
		if (dto.getCoverageAmount() == null || dto.getCoverageAmount().compareTo(BigDecimal.ZERO) <= 0) {
			throw new InsuranceClaimException("Coverage amount must be greater than 0.");
		}
		// Monthly Payable Amount 
		BigDecimal maxAllowedMonthly = dto.getCoverageAmount().divide(new BigDecimal("3"), 2, java.math.RoundingMode.HALF_UP);

		if (dto.getMonthlyPayableAmount().compareTo(maxAllowedMonthly) > 0) {
		    throw new InsuranceClaimException("Monthly payable amount is too high. For a coverage of " 
		            + dto.getCoverageAmount() + ", the maximum monthly premium allowed is " + maxAllowedMonthly);
		}

		if (dto.getClaimActivationPeriodMonths() == null || dto.getClaimActivationPeriodMonths() < 0) {
			throw new InsuranceClaimException("Claim activation period cannot be negative.");
		}

		if (dto.getPolicyDescription() == null || dto.getPolicyDescription().trim().isEmpty()) {
			throw new InsuranceClaimException("Policy description is mandatory.");
		}
	}

	// To DTO
	private PolicyDto toDto(PolicyEntity entity) {
		PolicyDto dto = new PolicyDto();
		dto.setPolicyId(entity.getPolicyId());
		dto.setPolicyName(entity.getPolicyName());
		dto.setCoverageAmount(entity.getCoverageAmount());
		dto.setMonthlyPayableAmount(entity.getMonthlyPayableAmount());
		dto.setClaimActivationPeriodMonths(entity.getClaimActivationPeriodMonths());
		dto.setPolicyDescription(entity.getPolicyDescription());
		dto.setIsActive(entity.getIsActive());
		return dto;
	}

	// To Entity
	private PolicyEntity toEntity(PolicyDto dto) {
		PolicyEntity entity = new PolicyEntity();
		entity.setPolicyId(dto.getPolicyId());
		entity.setPolicyName(dto.getPolicyName());
		entity.setCoverageAmount(dto.getCoverageAmount());
		entity.setMonthlyPayableAmount(dto.getMonthlyPayableAmount());
		entity.setClaimActivationPeriodMonths(dto.getClaimActivationPeriodMonths());
		entity.setPolicyDescription(dto.getPolicyDescription());
		entity.setIsActive(dto.getIsActive());
		return entity;
	}

	// Add
	public PolicyDto addPolicy(PolicyDto dto) throws InsuranceClaimException {
		if (dto == null)
			throw new InsuranceClaimException("Policy details are required.");

		validatePolicy(dto);

		Optional<PolicyEntity> existing = policyDao.findByPolicyName(dto.getPolicyName());
		if (existing.isPresent()) {
			throw new InsuranceClaimException("Policy with name '" + dto.getPolicyName() + "' already exists.");
		}

		PolicyEntity saved = policyDao.save(toEntity(dto));
		return toDto(saved);
	}

	// Update
	public PolicyDto updatePolicy(PolicyDto dto) throws InsuranceClaimException {
		if (dto == null || dto.getPolicyId() == null || dto.getPolicyId() <= 0)
			throw new InsuranceClaimException("Valid policy details are required.");

		validatePolicy(dto);

		Optional<PolicyEntity> existing = policyDao.findById(dto.getPolicyId());
		if (!existing.isPresent())
			throw new InsuranceClaimException("Policy with ID " + dto.getPolicyId() + " not found.");

		Optional<PolicyEntity> duplicate = policyDao.findByPolicyName(dto.getPolicyName());
		if (duplicate.isPresent() && !duplicate.get().getPolicyId().equals(dto.getPolicyId())) {
			throw new InsuranceClaimException("Policy with name '" + dto.getPolicyName() + "' already exists.");
		}

		PolicyEntity entity = existing.get();
		entity.setPolicyName(dto.getPolicyName());
		entity.setCoverageAmount(dto.getCoverageAmount());
		entity.setMonthlyPayableAmount(dto.getMonthlyPayableAmount());
		entity.setClaimActivationPeriodMonths(dto.getClaimActivationPeriodMonths());
		entity.setPolicyDescription(dto.getPolicyDescription());
		entity.setIsActive(dto.getIsActive());

		PolicyEntity saved = policyDao.save(entity);
		return toDto(saved);
	}

	// List All
	public List<PolicyDto> listPolicy() throws InsuranceClaimException {
		List<PolicyDto> list = policyDao.findAll().stream().map(this::toDto).collect(Collectors.toList());
		if (list.isEmpty())
			throw new InsuranceClaimException("No policies found.");
		return list;
	}

	// Find ID
	public Optional<PolicyDto> findPolicyById(int id) throws InsuranceClaimException {
		if (id <= 0)
			throw new InsuranceClaimException("Invalid policy ID.");
		return policyDao.findById(id).map(this::toDto);
	}

	// Find Name
	public Optional<PolicyDto> findPolicyByName(String name) throws InsuranceClaimException {
		if (name == null || name.trim().isEmpty())
			throw new InsuranceClaimException("Policy name is required for search.");
		return policyDao.findByPolicyName(name).map(this::toDto);
	}

	// List Active
	public List<PolicyDto> listActivePolicies() throws InsuranceClaimException {
		List<PolicyDto> list = policyDao.findActivePolicies().stream().map(this::toDto).collect(Collectors.toList());
		if (list.isEmpty())
			throw new InsuranceClaimException("No active policies found.");
		return list;
	}

	// Highest Coverage
	public Optional<PolicyDto> getPolicyWithHighestCoverage() throws InsuranceClaimException {
		List<PolicyEntity> list = policyDao.findPolicyWithHighestCoverage();
		if (list.isEmpty())
			throw new InsuranceClaimException("No policies available.");
		return Optional.of(toDto(list.get(0)));
	}

	// Statistics
	public List<Object[]> getCoverageStatistics() throws InsuranceClaimException {
		List<Object[]> stats = policyDao.getOverallCoverageStatistics();
		if (stats == null || stats.isEmpty())
			throw new InsuranceClaimException("No coverage statistics available.");
		return stats;
	}

	// Active Status Count
	public List<Object[]> getPolicyCountByActiveStatus() throws InsuranceClaimException {
		List<Object[]> data = policyDao.getPolicyCountByActiveStatus();
		if (data == null || data.isEmpty())
			throw new InsuranceClaimException("No policy status data available.");
		return data;
	}

	// Filter Coverage
	public List<PolicyDto> getPoliciesWithCoverageGreaterThan(Double amount) throws InsuranceClaimException {
		if (amount == null || amount <= 0)
			throw new InsuranceClaimException("Coverage amount must be greater than 0.");

		List<PolicyDto> list = policyDao.findPoliciesWithCoverageGreaterThan(amount).stream().map(this::toDto)
				.collect(Collectors.toList());

		if (list.isEmpty())
			throw new InsuranceClaimException("No policies found with coverage greater than " + amount);
		return list;
	}

	// Summaries
	public List<IPolicySummaryProjection> listPolicySummaries() throws InsuranceClaimException {
		List<IPolicySummaryProjection> list = policyDao.findAllPolicySummaries();
		if (list.isEmpty())
			throw new InsuranceClaimException("No policy summaries available.");
		return list;
	}
}