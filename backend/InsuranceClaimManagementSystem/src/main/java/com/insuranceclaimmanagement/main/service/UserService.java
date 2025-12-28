package com.insuranceclaimmanagement.main.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.insuranceclaimmanagement.main.bo.UserBO;
import com.insuranceclaimmanagement.main.dto.UsersDto;
import com.insuranceclaimmanagement.main.exception.InsuranceClaimException;

@Component
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserBO userBo;

    // Get
    public Optional<UsersDto> getUserWithDetails(Integer userId) throws InsuranceClaimException {
        logger.info("Finding User ID: {}", userId);
        try {
            Optional<UsersDto> user = userBo.getUserWithDetails(userId);
            user.ifPresent(u -> logger.info("Found: {}", u.getUserEmail()));
            return user;
        } catch (InsuranceClaimException e) {
            logger.error("Get failed: {}", e.getMessage());
            throw e;
        }
    }

    // Add
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = InsuranceClaimException.class)
    public UsersDto addUser(UsersDto usersDto) throws InsuranceClaimException {
        logger.info("Adding user: {}", usersDto.getUserEmail());
        try {
            UsersDto savedUser = userBo.addUser(usersDto);
            logger.info("Saved: ID {}", savedUser.getUserId());
            return savedUser;
        } catch (InsuranceClaimException e) {
            logger.error("Add failed: {}", e.getMessage());
            throw e;
        }
    }

    // Update
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = InsuranceClaimException.class)
    public UsersDto updateUser(UsersDto usersDto) throws InsuranceClaimException {
        logger.info("Updating User ID: {}", usersDto.getUserId());
        try {
            UsersDto updatedUser = userBo.updateUser(usersDto);
            logger.info("Updated: {}", updatedUser.getUserEmail());
            return updatedUser;
        } catch (InsuranceClaimException e) {
            logger.error("Update failed: {}", e.getMessage());
            throw e;
        }
    }

    // List
    public List<UsersDto> getAllUsersWithDetails() throws InsuranceClaimException {
        logger.info("Listing all users...");
        try {
            List<UsersDto> users = userBo.getAllUsersWithDetails();
            String details = users.stream()
                    .map(u -> u.getUserEmail() + "(" + u.getUserId() + ")")
                    .collect(Collectors.joining(", "));
            logger.info("Users found [{}]: {}", users.size(), details);
            return users;
        } catch (InsuranceClaimException e) {
            logger.error("List failed: {}", e.getMessage());
            throw e;
        }
    }
    public void updateUserProfilePic(Integer userId, String fileName) throws InsuranceClaimException {
        try {
            userBo.updateUserProfilePic(userId, fileName);
        } catch (InsuranceClaimException e) {
            throw e;
        }
    }
}