package com.insuranceclaimmanagement.main;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import com.insuranceclaimmanagement.main.dto.PolicyDto;
import com.insuranceclaimmanagement.main.dto.UserCreateRequestDto;
import com.insuranceclaimmanagement.main.dto.UserDetailsDto;
import com.insuranceclaimmanagement.main.dto.UsersDto;
import com.insuranceclaimmanagement.main.exception.InsuranceClaimException;
import com.insuranceclaimmanagement.main.service.PolicyService;
import com.insuranceclaimmanagement.main.service.UserService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
@EnableJpaAuditing
public class InsuranceClaimManagementSystemApplication {

	private static final Logger logger = LoggerFactory.getLogger(InsuranceClaimManagementSystemApplication.class);

	public static void main(String[] args) throws InsuranceClaimException {
		ApplicationContext ctx = SpringApplication.run(InsuranceClaimManagementSystemApplication.class, args);

		logger.info("Insurance Claim Management System started successfully!");

		// Get Service Beans
		UserService userService = ctx.getBean(UserService.class);
		PolicyService policyService = ctx.getBean(PolicyService.class);
		
			// Test User Service Methods
			//testUserService(userService);

			// Test Policy Service Methods
			// testPolicyService(policyService);
	

	}

	private static void testUserService(UserService userService) throws InsuranceClaimException { // 1. Add User with
		try {																						// Details
		UserCreateRequestDto newUser = new UserCreateRequestDto();
		newUser.setUserEmail("tes1.customer@example.com");
		newUser.setUserPassword("test123");
		newUser.setUserTypeId(2);
		newUser.setIsActive(true);
		/*
		 * UserDetailsDto userDetails = new UserDetailsDto();
		 * userDetails.setFullName("Test Customer");
		 * userDetails.setMobileNumber("9876543200"); userDetails.setGenderId(1);
		 * userDetails.setDateOfBirth(LocalDate.of(1990, 1, 1));
		 * userDetails.setCountryId(1); userDetails.setStateId(1);
		 * userDetails.setCityId(1); userDetails.setAddressLine("Test Address");
		 * userDetails.setPanNumber("TESTP1234T");
		 * userDetails.setAadhaarNumber("123456789000");
		 * userDetails.setBankAccountNumber("12345678900");
		 */

		/*
		 * newUser.setUserDetails(userDetails);
		 * 
		 * UsersDto createdUser = userService.addUser(newUser);
		 * System.out.println("User added successfully with ID: " +
		 * createdUser.getUserId());
		 * 
		 * // 2. Get User with Details
		 * 
		 * Optional<UsersDto> userWithDetails = userService.getUserWithDetails(1);
		 * System.out.println("2. getUserWithDetails: " + userDetails);
		 */
		 
		/*
		 * // 3. Get All Users with Details List<UsersDto> allUsers =
		 * userService.getAllUsersWithDetails();
		 * System.out.println("3. getAllUsersWithDetails: " + allUsers);
		 */
		}catch (Exception e) {
		    e.printStackTrace(); // ✅ Show the stack trace
		    System.out.println("Error: " + e.getMessage());
		}
	}

	private static void testPolicyService(PolicyService policyService) throws InsuranceClaimException {

		// 1. Add Policy
try {
		PolicyDto newPolicy = new PolicyDto();
		newPolicy.setPolicyName("Test OHealth Policy");
		newPolicy.setCoverageAmount(new BigDecimal("508000.00"));
		newPolicy.setMonthlyPayableAmount(new BigDecimal("1500.00"));
		newPolicy.setClaimActivationPeriodMonths(3);
		newPolicy.setPolicyDescription("Test health insurance policy");
		newPolicy.setIsActive(true);

		PolicyDto createdPolicy = policyService.addPolicy(newPolicy);
		System.out.println("Policy added successfully with ID: " + createdPolicy.getPolicyId());

		// 2. Get Policy by ID
		Optional<PolicyDto> policy = policyService.findPolicyById(1);
		System.out.println("2. findPolicy: " + policy);

		// 3. List All Policies
		List<PolicyDto> allPolicies = policyService.listPolicy();
		System.out.println("3. listPolicy: " + allPolicies);

		// 4. List Active Policies
		List<PolicyDto> activePolicies = policyService.listActivePolicies();
		System.out.println("4. listActivePolicies: " + activePolicies);

		// 5. Get Policy with Highest Coverage
		Optional<PolicyDto> highestCoverage = policyService.getPolicyWithHighestCoverage();
		System.out.println("5. getPolicyWithHighestCoverage: " + highestCoverage);

		// 6. Get Policies with Coverage > Amount
		List<PolicyDto> highCoveragePolicies = policyService.getPoliciesWithCoverageGreaterThan(100000.0);
		System.out.println("6. getPoliciesWithCoverageGreaterThan: " + highCoveragePolicies);

		// 7. Update Policy
		if (policy.isPresent()) {
			PolicyDto policyToUpdate = policy.get();
			policyToUpdate.setPolicyName("Updated Health Policy Premium");
			policyToUpdate.setCoverageAmount(new BigDecimal("750000.00"));
			policyToUpdate.setMonthlyPayableAmount(new BigDecimal("2000.00"));
			policyToUpdate.setPolicyDescription("Updated premium health insurance policy with enhanced coverage");
			PolicyDto updatedPolicy = policyService.updatePolicy(policyToUpdate);
			System.out.println("Policy updated successfully with ID: " + updatedPolicy.getPolicyId());
		}

		// 8. Get Policy Summary
		List<?> policySummaries = policyService.listPolicySummaries();
		System.out.println("8. listPolicySummary: " + policySummaries);

		// 9. Policy Status Count
		List<Object[]> act = policyService.getPolicyCountByActiveStatus();
		System.out.println("9. PolicyStatus:");
		for (Object[] row : act) {
			Boolean isActive = (Boolean) row[0];
			Long count = ((Number) row[1]).longValue();
			System.out.println("   Active: " + isActive + ", Count: " + count);
		}

		// 10. Coverage Statistics
		List<Object[]> statistics = policyService.getCoverageStatistics();
		System.out.println("10. PolicyStatistics:");
		for (Object[] row : statistics) {
			System.out.println("   Min: " + row[0] + ", Max: " + row[1] + ", Avg: " + row[2] + ", Total: " + row[3]
					+ ", Count: " + row[4]);
		}
	}catch (Exception e) {
	    
	    System.out.println("Error: " + e.getMessage());

	}

	}
}
