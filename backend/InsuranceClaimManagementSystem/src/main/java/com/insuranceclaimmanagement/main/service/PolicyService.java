package com.insuranceclaimmanagement.main.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.insuranceclaimmanagement.main.bo.PolicyBO;
import com.insuranceclaimmanagement.main.dao.IPolicySummaryProjection;
import com.insuranceclaimmanagement.main.dto.PolicyDto;
import com.insuranceclaimmanagement.main.exception.InsuranceClaimException;

@Component
public class PolicyService {

	private static final Logger logger = LoggerFactory.getLogger(PolicyService.class);

	@Autowired
	private PolicyBO policyBO;

	// Add
	public PolicyDto addPolicy(PolicyDto dto) throws InsuranceClaimException {
		logger.info("Adding policy: {}", dto.getPolicyName());
		try {
			PolicyDto saved = policyBO.addPolicy(dto);
			logger.info("Saved: ID {}", saved.getPolicyId());
			return saved;
		} catch (InsuranceClaimException e) {
			logger.error("Add failed: {}", e.getMessage());
			throw e;
		}
	}

	// List
	public List<PolicyDto> listPolicy() throws InsuranceClaimException {
		logger.info("Listing all policies...");
		try {
			List<PolicyDto> list = policyBO.listPolicy();
			String details = list.stream().map(p -> p.getPolicyName() + "(" + p.getPolicyId() + ")")
					.collect(Collectors.joining(", "));
			logger.info("Policies found [{}]: {}", list.size(), details);
			return list;
		} catch (InsuranceClaimException e) {
			logger.error("List failed: {}", e.getMessage());
			throw e;
		}
	}

	// FindID
	public Optional<PolicyDto> findPolicyById(int id) throws InsuranceClaimException {
		logger.info("Finding ID: {}", id);
		try {
			Optional<PolicyDto> policy = policyBO.findPolicyById(id);
			policy.ifPresent(p -> logger.info("Found: {}", p.getPolicyName()));
			return policy;
		} catch (InsuranceClaimException e) {
			logger.error("FindID failed: {}", e.getMessage());
			throw e;
		}
	}

	// FindName
	public Optional<PolicyDto> findPolicyByName(String name) throws InsuranceClaimException {
		logger.info("Finding Name: {}", name);
		try {
			Optional<PolicyDto> policy = policyBO.findPolicyByName(name);
			policy.ifPresent(p -> logger.info("Found ID: {}", p.getPolicyId()));
			return policy;
		} catch (InsuranceClaimException e) {
			logger.error("FindName failed: {}", e.getMessage());
			throw e;
		}
	}

	// Update
	public PolicyDto updatePolicy(PolicyDto dto) throws InsuranceClaimException {
		logger.info("Updating ID: {}", dto.getPolicyId());
		try {
			PolicyDto updated = policyBO.updatePolicy(dto);
			logger.info("Updated: {}", updated.getPolicyName());
			return updated;
		} catch (InsuranceClaimException e) {
			logger.error("Update failed: {}", e.getMessage());
			throw e;
		}
	}

	// ListActive
	public List<PolicyDto> listActivePolicies() throws InsuranceClaimException {
		logger.info("Listing active policies...");
		try {
			List<PolicyDto> active = policyBO.listActivePolicies();
			String names = active.stream().map(PolicyDto::getPolicyName).collect(Collectors.joining(", "));
			logger.info("Active [{}]: {}", active.size(), names);
			return active;
		} catch (InsuranceClaimException e) {
			logger.error("ListActive failed: {}", e.getMessage());
			throw e;
		}
	}

	// HighestCoverage
	public Optional<PolicyDto> getPolicyWithHighestCoverage() throws InsuranceClaimException {
		logger.info("Finding highest coverage...");
		try {
			Optional<PolicyDto> policy = policyBO.getPolicyWithHighestCoverage();
			policy.ifPresent(p -> logger.info("Highest: {} - {}", p.getPolicyName(), p.getCoverageAmount()));
			return policy;
		} catch (InsuranceClaimException e) {
			logger.error("HighestCoverage failed: {}", e.getMessage());
			throw e;
		}
	}

	// Summaries
	public List<IPolicySummaryProjection> listPolicySummaries() throws InsuranceClaimException {
		logger.info("Listing summaries...");
		try {
			List<IPolicySummaryProjection> summaries = policyBO.listPolicySummaries();
			String data = summaries.stream().map(s -> s.getPolicyName() + ":" + s.getPolicyId())
					.collect(Collectors.joining(", "));
			logger.info("Summaries: {}", data);
			return summaries;
		} catch (InsuranceClaimException e) {
			logger.error("Summaries failed: {}", e.getMessage());
			throw e;
		}
	}

	// StatusCount
	public List<Object[]> getPolicyCountByActiveStatus() throws InsuranceClaimException {
		logger.info("Counting by status...");
		try {
			List<Object[]> counts = policyBO.getPolicyCountByActiveStatus();
			counts.forEach(c -> logger.info("Status {}: Count {}", c[0], c[1]));
			return counts;
		} catch (InsuranceClaimException e) {
			logger.error("StatusCount failed: {}", e.getMessage());
			throw e;
		}
	}

	// Statistics
	public List<Object[]> getCoverageStatistics() throws InsuranceClaimException {
		logger.info("Fetching statistics...");
		try {
			List<Object[]> stats = policyBO.getCoverageStatistics();
			if (!stats.isEmpty()) {
				Object[] r = stats.get(0);
				logger.info("Min: {}, Max: {}, Avg: {}, Sum: {}, Total: {}", r[0], r[1], r[2], r[3], r[4]);
			}
			return stats;
		} catch (InsuranceClaimException e) {
			logger.error("Statistics failed: {}", e.getMessage());
			throw e;
		}
	}

	// FilterCoverage
	public List<PolicyDto> getPoliciesWithCoverageGreaterThan(Double amount) throws InsuranceClaimException {
		logger.info("Filtering coverage > {}", amount);
		try {
			List<PolicyDto> policies = policyBO.getPoliciesWithCoverageGreaterThan(amount);
			String results = policies.stream().map(p -> p.getPolicyName() + "(" + p.getCoverageAmount() + ")")
					.collect(Collectors.joining(", "));
			logger.info("Filtered [{}]: {}", policies.size(), results);
			return policies;
		} catch (InsuranceClaimException e) {
			logger.error("Filter failed: {}", e.getMessage());
			throw e;
		}
	}
}