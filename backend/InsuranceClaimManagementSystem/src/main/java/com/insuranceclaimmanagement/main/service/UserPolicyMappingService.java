package com.insuranceclaimmanagement.main.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insuranceclaimmanagement.main.bo.UserPolicyMappingBO;
import com.insuranceclaimmanagement.main.dao.IUserFullReportProjection;
import com.insuranceclaimmanagement.main.dto.UserPolicyMappingDto;
import com.insuranceclaimmanagement.main.exception.InsuranceClaimException;

@Service
public class UserPolicyMappingService {

    private static final Logger logger = LoggerFactory.getLogger(UserPolicyMappingService.class);

    @Autowired
    private UserPolicyMappingBO mappingBO;

    // Add
    public UserPolicyMappingDto addUserPolicyMapping(UserPolicyMappingDto dto) throws InsuranceClaimException {
        logger.info("Mapping User {} to Policy {}", dto.getUserId(), dto.getPolicyId());
        try {
            UserPolicyMappingDto saved = mappingBO.addUserPolicyMapping(dto);
            logger.info("Saved: Mapping ID {}", saved.getUserPolicyMappingId());
            return saved;
        } catch (InsuranceClaimException e) {
            logger.error("Add failed: {}", e.getMessage());
            throw e;
        }
    }

    // Update
    public UserPolicyMappingDto updateUserPolicyMapping(UserPolicyMappingDto dto) throws InsuranceClaimException {
        logger.info("Updating Mapping ID: {}", dto.getUserPolicyMappingId());
        try {
            UserPolicyMappingDto updated = mappingBO.updateUserPolicyMapping(dto);
            logger.info("Updated: ID {}", updated.getUserPolicyMappingId());
            return updated;
        } catch (InsuranceClaimException e) {
            logger.error("Update failed: {}", e.getMessage());
            throw e;
        }
    }

    // List
    public List<UserPolicyMappingDto> listUserPolicyMappings() throws InsuranceClaimException {
        logger.info("Listing all mappings...");
        try {
            List<UserPolicyMappingDto> list = mappingBO.listUserPolicyMappings();
            String ids = list.stream()
                    .map(m -> String.valueOf(m.getUserPolicyMappingId()))
                    .collect(Collectors.joining(", "));
            logger.info("Mappings found [{}]: {}", list.size(), ids);
            return list;
        } catch (InsuranceClaimException e) {
            logger.error("List failed: {}", e.getMessage());
            throw e;
        }
    }

    // FindID
    public Optional<UserPolicyMappingDto> findMappingById(int id) throws InsuranceClaimException {
        logger.info("Finding ID: {}", id);
        try {
            Optional<UserPolicyMappingDto> mapping = mappingBO.findMappingById(id);
            mapping.ifPresent(m -> logger.info("Found: User {} - Policy {}", m.getUserId(), m.getPolicyId()));
            return mapping;
        } catch (InsuranceClaimException e) {
            logger.error("FindID failed: {}", e.getMessage());
            throw e;
        }
    }
    
    public List<IUserFullReportProjection> getFullSystemReport() throws InsuranceClaimException {
        logger.info("Generating Comprehensive System Report...");
        try {
            List<IUserFullReportProjection> data = mappingBO.getFullSystemReport();
            logger.info("Report generated with {} records.", data.size());
            return data;
        } catch (InsuranceClaimException e) {
            logger.error("Report generation failed: {}", e.getMessage());
            throw e;
        }
    }
}