package com.insuranceclaimmanagement.main.bo;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.insuranceclaimmanagement.main.dao.IUserDAO;
import com.insuranceclaimmanagement.main.dto.UserDetailsDto;
import com.insuranceclaimmanagement.main.dto.UsersDto;
import com.insuranceclaimmanagement.main.entity.MasterCityEntity;
import com.insuranceclaimmanagement.main.entity.MasterCountryEntity;
import com.insuranceclaimmanagement.main.entity.MasterGenderEntity;
import com.insuranceclaimmanagement.main.entity.MasterStateEntity;
import com.insuranceclaimmanagement.main.entity.MasterUserTypeEntity;
import com.insuranceclaimmanagement.main.entity.UserDetailsEntity;
import com.insuranceclaimmanagement.main.entity.UsersEntity;
import com.insuranceclaimmanagement.main.exception.InsuranceClaimException;

@Component
public class UserBO {

	@Autowired
	private IUserDAO userDao;

	// Add User
	@Transactional(propagation = Propagation.MANDATORY, rollbackFor = InsuranceClaimException.class)
	public UsersDto addUser(UsersDto dto) throws InsuranceClaimException {
		if (dto == null || dto.getUserDetails() == null)
			throw new InsuranceClaimException("User details are required.");

		validateUserDetails(dto.getUserDetails());

		// Unique Email Check
		if (userDao.findByUserEmail(dto.getUserEmail()).isPresent()) {
			throw new InsuranceClaimException("Email '" + dto.getUserEmail() + "' is already registered.");
		}

	
		checkUniqueness(dto.getUserDetails(), null);

		UsersEntity userEntity = toUserEntity(dto);

		if (dto.getCreatedByUserId() != null) {
			UsersEntity creator = userDao.findById(dto.getCreatedByUserId())
					.orElseThrow(() -> new InsuranceClaimException("Creator user not found."));
			userEntity.setCreatedByUser(creator);
		}

		UserDetailsEntity userDetailsEntity = toUserDetailsEntity(dto.getUserDetails());
		userDetailsEntity.setUser(userEntity);
		userEntity.setUserDetails(userDetailsEntity);

		return toUserDto(userDao.save(userEntity));
	}

	// Update User
	@Transactional(propagation = Propagation.MANDATORY, rollbackFor = InsuranceClaimException.class)
	public UsersDto updateUser(UsersDto dto) throws InsuranceClaimException {
		if (dto == null || dto.getUserId() == null || dto.getUserDetails() == null)
			throw new InsuranceClaimException("User ID and details are required.");

		validateUserDetails(dto.getUserDetails());

		UsersEntity existingUser = userDao.findById(dto.getUserId())
				.orElseThrow(() -> new InsuranceClaimException("User not found."));

		// Email uniqueness check
		Optional<UsersEntity> emailUser = userDao.findByUserEmail(dto.getUserEmail());
		if (emailUser.isPresent() && !emailUser.get().getUserId().equals(dto.getUserId())) {
			throw new InsuranceClaimException("Email '" + dto.getUserEmail() + "' is already taken.");
		}

		// Unique Check for Mobile/PAN/Aadhaar/Bank
		checkUniqueness(dto.getUserDetails(), dto.getUserId());

		existingUser.setUserEmail(dto.getUserEmail());
		if (dto.getUserPassword() != null && !dto.getUserPassword().isEmpty()) {
			existingUser.setUserPassword(dto.getUserPassword());
		}
		existingUser.setIsActive(dto.getIsActive());

		if (dto.getUserTypeId() != null) {
			MasterUserTypeEntity userType = new MasterUserTypeEntity();
			userType.setUserTypeId(dto.getUserTypeId());
			existingUser.setUserType(userType);
		}

		if (dto.getUpdatedByUserId() != null) {
			UsersEntity updater = userDao.findById(dto.getUpdatedByUserId())
					.orElseThrow(() -> new InsuranceClaimException("Updater user not found."));
			existingUser.setUpdatedByUser(updater);
		}

		UserDetailsEntity details = existingUser.getUserDetails();
		if (details == null) {
			details = new UserDetailsEntity();
			details.setUser(existingUser);
		}

		UserDetailsDto dDto = dto.getUserDetails();
		details.setFullName(dDto.getFullName());
		details.setMobileNumber(dDto.getMobileNumber());
		details.setDateOfBirth(dDto.getDateOfBirth());
		details.setAddressLine(dDto.getAddressLine());
		details.setPanNumber(dDto.getPanNumber());
		details.setAadhaarNumber(dDto.getAadhaarNumber());
		details.setBankAccountNumber(dDto.getBankAccountNumber());
		details.setProfileImageUrl(dDto.getProfileImageUrl());

		MasterGenderEntity g = new MasterGenderEntity(); g.setGenderId(dDto.getGenderId()); details.setGender(g);
		MasterCountryEntity c = new MasterCountryEntity(); c.setCountryId(dDto.getCountryId()); details.setCountry(c);
		MasterStateEntity s = new MasterStateEntity(); s.setStateId(dDto.getStateId()); details.setState(s);
		MasterCityEntity ci = new MasterCityEntity(); ci.setCityId(dDto.getCityId()); details.setCity(ci);

		existingUser.setUserDetails(details);
		return toUserDto(userDao.save(existingUser));
	}

	// 🔹 Updated Helper Method for all Unique Checks
	private void checkUniqueness(UserDetailsDto details, Integer currentUserId) throws InsuranceClaimException {
		
		// 1. Mobile Check
		Optional<UsersEntity> mobileUser = userDao.findByUserDetails_MobileNumber(details.getMobileNumber());
		if (mobileUser.isPresent() && (currentUserId == null || !mobileUser.get().getUserId().equals(currentUserId))) {
			throw new InsuranceClaimException("Mobile number '" + details.getMobileNumber() + "' is already registered.");
		}

		// 2. PAN Check
		Optional<UsersEntity> panUser = userDao.findByUserDetails_PanNumber(details.getPanNumber());
		if (panUser.isPresent() && (currentUserId == null || !panUser.get().getUserId().equals(currentUserId))) {
			throw new InsuranceClaimException("PAN Number '" + details.getPanNumber() + "' is already registered.");
		}

		// 3. Aadhaar Check
		Optional<UsersEntity> aadhaarUser = userDao.findByUserDetails_AadhaarNumber(details.getAadhaarNumber());
		if (aadhaarUser.isPresent() && (currentUserId == null || !aadhaarUser.get().getUserId().equals(currentUserId))) {
			throw new InsuranceClaimException("Aadhaar Number '" + details.getAadhaarNumber() + "' is already registered.");
		}

		// 4. Bank Account Check
		Optional<UsersEntity> bankUser = userDao.findByUserDetails_BankAccountNumber(details.getBankAccountNumber());
		if (bankUser.isPresent() && (currentUserId == null || !bankUser.get().getUserId().equals(currentUserId))) {
			throw new InsuranceClaimException("Bank Account number '" + details.getBankAccountNumber() + "' is already registered.");
		}
	}

	private void validateUserDetails(UserDetailsDto dDto) throws InsuranceClaimException {
		if (dDto.getFullName() == null || dDto.getMobileNumber() == null || dDto.getDateOfBirth() == null
				|| dDto.getAddressLine() == null || dDto.getPanNumber() == null || dDto.getAadhaarNumber() == null
				|| dDto.getBankAccountNumber() == null || dDto.getGenderId() == null || dDto.getCountryId() == null
				|| dDto.getStateId() == null || dDto.getCityId() == null) {
			throw new InsuranceClaimException("All fields except Profile Image are mandatory.");
		}

		if (!dDto.getFullName().matches("^[a-zA-Z\\s]+$")) {
			throw new InsuranceClaimException("Full Name should contain only letters.");
		}

		if (!dDto.getMobileNumber().matches("^[6-9]\\d{9}$")) {
			throw new InsuranceClaimException("Invalid 10-digit mobile number.");
		}

		if (!dDto.getPanNumber().matches("[A-Z]{5}[0-9]{4}[A-Z]{1}")) {
			throw new InsuranceClaimException("Invalid PAN format.");
		}

		if (!dDto.getAadhaarNumber().matches("^\\d{12}$")) {
			throw new InsuranceClaimException("Aadhaar must be exactly 12 digits.");
		}

		if (!dDto.getBankAccountNumber().matches("^\\d{9,18}$")) {
			throw new InsuranceClaimException("Bank account should be between 9 to 18 digits.");
		}
	}

   
	public Optional<UsersDto> getUserWithDetails(Integer userId) throws InsuranceClaimException {
		if (userId == null || userId <= 0)
			throw new InsuranceClaimException("Valid user ID is required.");
		return userDao.findByIdWithUserDetails(userId).map(this::toUserDto);
	}

	public List<UsersDto> getAllUsersWithDetails() throws InsuranceClaimException {
		List<UsersDto> users = userDao.findAllWithUserDetails().stream().map(this::toUserDto).collect(Collectors.toList());
		if (users.isEmpty()) throw new InsuranceClaimException("No users found.");
		return users;
	}

	private UsersEntity toUserEntity(UsersDto dto) {
		UsersEntity entity = new UsersEntity();
		entity.setUserId(dto.getUserId());
		entity.setUserEmail(dto.getUserEmail());
		entity.setUserPassword(dto.getUserPassword());
		entity.setIsActive(dto.getIsActive() != null ? dto.getIsActive() : true);
		if (dto.getUserTypeId() != null) {
			MasterUserTypeEntity userType = new MasterUserTypeEntity();
			userType.setUserTypeId(dto.getUserTypeId());
			entity.setUserType(userType);
		}
		return entity;
	}

	private UserDetailsEntity toUserDetailsEntity(UserDetailsDto dto) {
		UserDetailsEntity entity = new UserDetailsEntity();
		entity.setFullName(dto.getFullName());
		entity.setMobileNumber(dto.getMobileNumber());
		entity.setDateOfBirth(dto.getDateOfBirth());
		entity.setAddressLine(dto.getAddressLine());
		entity.setPanNumber(dto.getPanNumber());
		entity.setAadhaarNumber(dto.getAadhaarNumber());
		entity.setBankAccountNumber(dto.getBankAccountNumber());
		entity.setProfileImageUrl(dto.getProfileImageUrl());
		MasterGenderEntity g = new MasterGenderEntity(); g.setGenderId(dto.getGenderId()); entity.setGender(g);
		MasterCountryEntity c = new MasterCountryEntity(); c.setCountryId(dto.getCountryId()); entity.setCountry(c);
		MasterStateEntity s = new MasterStateEntity(); s.setStateId(dto.getStateId()); entity.setState(s);
		MasterCityEntity ci = new MasterCityEntity(); ci.setCityId(dto.getCityId()); entity.setCity(ci);
		return entity;
	}

	private UsersDto toUserDto(UsersEntity entity) {
		UsersDto dto = new UsersDto();
		dto.setUserId(entity.getUserId());
		dto.setUserEmail(entity.getUserEmail());
		dto.setUserPassword(entity.getUserPassword());
		dto.setUserTypeId(entity.getUserType() != null ? entity.getUserType().getUserTypeId() : null);
		dto.setIsActive(entity.getIsActive());
		dto.setCreatedByUserId(entity.getCreatedByUser() != null ? entity.getCreatedByUser().getUserId() : null);
		dto.setCreatedAt(entity.getCreatedAt());
		dto.setUpdatedByUserId(entity.getUpdatedByUser() != null ? entity.getUpdatedByUser().getUserId() : null);
		dto.setUpdatedAt(entity.getUpdatedAt());
		if (entity.getUserDetails() != null) {
			dto.setUserDetails(toUserDetailsDto(entity.getUserDetails()));
		}
		return dto;
	}

	private UserDetailsDto toUserDetailsDto(UserDetailsEntity userDetails) {
		UserDetailsDto dto = new UserDetailsDto();
		dto.setUserDetailsId(userDetails.getUserDetailsId());
		dto.setUserId(userDetails.getUser().getUserId());
		dto.setFullName(userDetails.getFullName());
		dto.setMobileNumber(userDetails.getMobileNumber());
		dto.setGenderId(userDetails.getGender() != null ? userDetails.getGender().getGenderId() : null);
		dto.setDateOfBirth(userDetails.getDateOfBirth());
		dto.setCountryId(userDetails.getCountry() != null ? userDetails.getCountry().getCountryId() : null);
		dto.setStateId(userDetails.getState() != null ? userDetails.getState().getStateId() : null);
		dto.setCityId(userDetails.getCity() != null ? userDetails.getCity().getCityId() : null);
		dto.setAddressLine(userDetails.getAddressLine());
		dto.setPanNumber(userDetails.getPanNumber());
		dto.setAadhaarNumber(userDetails.getAadhaarNumber());
		dto.setBankAccountNumber(userDetails.getBankAccountNumber());
		dto.setProfileImageUrl(userDetails.getProfileImageUrl());
		return dto;
	}
	@Transactional(propagation = Propagation.REQUIRED, rollbackFor = InsuranceClaimException.class)
	public void updateUserProfilePic(Integer userId, String fileName) throws InsuranceClaimException {
	    UsersEntity user = userDao.findById(userId)
	            .orElseThrow(() -> new InsuranceClaimException("User not found"));
	    
	    if (user.getUserDetails() != null) {
	        user.getUserDetails().setProfileImageUrl(fileName);
	        userDao.save(user);
	    }
	}
}