package com.insuranceclaimmanagement.main.bo;

import java.time.LocalDate; 
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.insuranceclaimmanagement.main.dao.IUserPolicyMappingDAO;
import com.insuranceclaimmanagement.main.dao.IPolicyDAO;
import com.insuranceclaimmanagement.main.dao.IUserDAO;
import com.insuranceclaimmanagement.main.dao.IUserFullReportProjection;
import com.insuranceclaimmanagement.main.dto.UserPolicyMappingDto;
import com.insuranceclaimmanagement.main.entity.UserPolicyMappingEntity;
import com.insuranceclaimmanagement.main.entity.PolicyEntity;
import com.insuranceclaimmanagement.main.entity.UsersEntity;
import com.insuranceclaimmanagement.main.exception.InsuranceClaimException;

@Component
public class UserPolicyMappingBO {

	@Autowired
	private IUserPolicyMappingDAO mappingDao;

	@Autowired
	private IPolicyDAO policyDao;

	@Autowired
	private IUserDAO userDao;

	// Validate
	private void validateMapping(UserPolicyMappingDto dto) throws InsuranceClaimException {
		if (dto.getPolicyId() == null || dto.getPolicyId() <= 0) {
			throw new InsuranceClaimException("Valid Policy ID is mandatory.");
		}
		if (dto.getUserId() == null || dto.getUserId() <= 0) {
			throw new InsuranceClaimException("Valid User ID is mandatory.");
		}
		if (dto.getPolicyTakenDate() == null) {
			throw new InsuranceClaimException("Policy taken date is mandatory.");
		}
		
		if (dto.getPolicyTakenDate().isAfter(LocalDate.now())) {
			throw new InsuranceClaimException("Activation date cannot be in the future.");
		}
		
		if (dto.getIsActive() == null) {
			throw new InsuranceClaimException("Active status is mandatory.");
		}
	}

	// Add 
	public UserPolicyMappingDto addUserPolicyMapping(UserPolicyMappingDto dto) throws InsuranceClaimException {
		if (dto == null)
			throw new InsuranceClaimException("Mapping details are required.");

		validateMapping(dto);

		Optional<UserPolicyMappingEntity> duplicate = mappingDao.findByUser_UserIdAndPolicy_PolicyId(dto.getUserId(), dto.getPolicyId());
		if (duplicate.isPresent()) {
			throw new InsuranceClaimException("This policy is already assigned to this user.");
		}

		UserPolicyMappingEntity entity = toEntity(dto);
		UserPolicyMappingEntity saved = mappingDao.save(entity);
		return toDto(saved);
	}

	// Update 
	public UserPolicyMappingDto updateUserPolicyMapping(UserPolicyMappingDto dto) throws InsuranceClaimException {
		if (dto == null || dto.getUserPolicyMappingId() == null || dto.getUserPolicyMappingId() <= 0)
			throw new InsuranceClaimException("Valid mapping ID is required for update.");

		validateMapping(dto);

		Optional<UserPolicyMappingEntity> conflict = mappingDao.findByUser_UserIdAndPolicy_PolicyId(dto.getUserId(), dto.getPolicyId());
		if (conflict.isPresent() && !conflict.get().getUserPolicyMappingId().equals(dto.getUserPolicyMappingId())) {
			throw new InsuranceClaimException("This user-policy assignment already exists in another record.");
		}

		UserPolicyMappingEntity existing = mappingDao.findById(dto.getUserPolicyMappingId())
				.orElseThrow(() -> new InsuranceClaimException("Mapping not found."));

		PolicyEntity policy = policyDao.findById(dto.getPolicyId())
				.orElseThrow(() -> new InsuranceClaimException("Policy not found."));
		UsersEntity user = userDao.findById(dto.getUserId())
				.orElseThrow(() -> new InsuranceClaimException("User not found."));

		existing.setPolicy(policy);
		existing.setUser(user);
		existing.setPolicyTakenDate(dto.getPolicyTakenDate());
		existing.setIsActive(dto.getIsActive());

		return toDto(mappingDao.save(existing));
	}

	private UserPolicyMappingDto toDto(UserPolicyMappingEntity entity) {
		UserPolicyMappingDto dto = new UserPolicyMappingDto();
		dto.setUserPolicyMappingId(entity.getUserPolicyMappingId());
		if (entity.getPolicy() != null) {
			dto.setPolicyId(entity.getPolicy().getPolicyId());
		}
		if (entity.getUser() != null) {
			dto.setUserId(entity.getUser().getUserId());
		}
		dto.setPolicyTakenDate(entity.getPolicyTakenDate());
		dto.setIsActive(entity.getIsActive());
		return dto;
	}

	private UserPolicyMappingEntity toEntity(UserPolicyMappingDto dto) throws InsuranceClaimException {
		UserPolicyMappingEntity entity = new UserPolicyMappingEntity();
		entity.setUserPolicyMappingId(dto.getUserPolicyMappingId());

		PolicyEntity policy = policyDao.findById(dto.getPolicyId())
				.orElseThrow(() -> new InsuranceClaimException("Policy not found with ID: " + dto.getPolicyId()));

		UsersEntity user = userDao.findById(dto.getUserId())
				.orElseThrow(() -> new InsuranceClaimException("User not found with ID: " + dto.getUserId()));

		entity.setPolicy(policy);
		entity.setUser(user);
		entity.setPolicyTakenDate(dto.getPolicyTakenDate());
		entity.setIsActive(dto.getIsActive());
		return entity;
	}

	public List<UserPolicyMappingDto> listUserPolicyMappings() throws InsuranceClaimException {
		List<UserPolicyMappingEntity> entities = mappingDao.findAll();
		if (entities.isEmpty())
			throw new InsuranceClaimException("No mappings found.");
		return entities.stream().map(this::toDto).collect(Collectors.toList());
	}

	public Optional<UserPolicyMappingDto> findMappingById(int id) throws InsuranceClaimException {
		if (id <= 0)
			throw new InsuranceClaimException("Invalid ID.");
		return mappingDao.findById(id).map(this::toDto);
	}
	
	public List<IUserFullReportProjection> getFullSystemReport() throws InsuranceClaimException {
	    List<IUserFullReportProjection> report = mappingDao.findAllUserDetailsAndPolicies();
	    if (report.isEmpty()) throw new InsuranceClaimException("No mapping records found for report.");
	    return report;
	}
}