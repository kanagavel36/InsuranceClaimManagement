package com.insuranceclaimmanagement.main.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.insuranceclaimmanagement.main.entity.UserPolicyMappingEntity;

@Repository
public interface IUserPolicyMappingDAO extends JpaRepository<UserPolicyMappingEntity, Integer> {
	Optional<UserPolicyMappingEntity> findByUser_UserIdAndPolicy_PolicyId(Integer userId, Integer policyId);
	
	@Query("SELECT " + "u.userId as userId, u.userEmail as userEmail, u.isActive as userIsActive, "
			+ "ut.userTypeId as userTypeId, ut.userTypeName as userTypeName, "
			+ "ud.fullName as fullName, ud.mobileNumber as mobileNumber, ud.dateOfBirth as dateOfBirth, "
			+ "ud.addressLine as addressLine, ud.panNumber as panNumber, ud.aadhaarNumber as aadhaarNumber, "
			+ "ud.bankAccountNumber as bankAccountNumber, ud.profileImageUrl as profileImageUrl, "
			+ "g.genderId as genderId, g.genderName as genderName, "
			+ "co.countryId as countryId, co.countryName as countryName, "
			+ "s.stateId as stateId, s.stateName as stateName, " + "ci.cityId as cityId, ci.cityName as cityName, "
			+ "p.policyId as policyId, p.policyName as policyName, p.coverageAmount as coverageAmount, "
			+ "p.monthlyPayableAmount as monthlyPayableAmount, p.claimActivationPeriodMonths as claimActivationPeriodMonths, "
			+ "p.policyDescription as policyDescription, "
			+ "upm.userPolicyMappingId as userPolicyMappingId, upm.policyTakenDate as policyTakenDate, upm.isActive as mappingIsActive "
			+ "FROM UserPolicyMappingEntity upm " + "JOIN upm.user u " + "JOIN u.userType ut "
			+ "JOIN u.userDetails ud " + "JOIN ud.gender g " + "JOIN ud.country co " + "JOIN ud.state s "
			+ "JOIN ud.city ci " + "JOIN upm.policy p")
	List<IUserFullReportProjection> findAllUserDetailsAndPolicies();
}