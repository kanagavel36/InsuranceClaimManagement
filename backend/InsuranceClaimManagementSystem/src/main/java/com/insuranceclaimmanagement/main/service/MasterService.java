package com.insuranceclaimmanagement.main.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insuranceclaimmanagement.main.bo.MasterBO;
import com.insuranceclaimmanagement.main.dto.*;

@Service
public class MasterService {

    private static final Logger logger = LoggerFactory.getLogger(MasterService.class);

    @Autowired
    private MasterBO masterBo;

    // UserTypes
    public List<MasterUserTypeDto> getAllUserTypes() {
        logger.info("Fetching all user types...");
        try {
            List<MasterUserTypeDto> list = masterBo.getAllUserTypes();
            String details = list.stream().map(MasterUserTypeDto::getUserTypeName).collect(Collectors.joining(", "));
            logger.info("UserTypes found [{}]: {}", list.size(), details);
            return list;
        } catch (Exception e) {
            logger.error("UserTypes fetch failed: {}", e.getMessage());
            throw e;
        }
    }

    // Genders
    public List<MasterGenderDto> getAllGenders() {
        logger.info("Fetching all genders...");
        try {
            List<MasterGenderDto> list = masterBo.getAllGenders();
            String details = list.stream().map(MasterGenderDto::getGenderName).collect(Collectors.joining(", "));
            logger.info("Genders found [{}]: {}", list.size(), details);
            return list;
        } catch (Exception e) {
            logger.error("Genders fetch failed: {}", e.getMessage());
            throw e;
        }
    }

    // Countries
    public List<MasterCountryDto> getAllCountries() {
        logger.info("Fetching all countries...");
        try {
            List<MasterCountryDto> list = masterBo.getAllCountries();
            String details = list.stream().map(MasterCountryDto::getCountryName).collect(Collectors.joining(", "));
            logger.info("Countries found [{}]: {}", list.size(), details);
            return list;
        } catch (Exception e) {
            logger.error("Countries fetch failed: {}", e.getMessage());
            throw e;
        }
    }

    // States
    public List<MasterStateDto> getStatesByCountry(Integer countryId) {
        logger.info("Fetching states for country ID: {}", countryId);
        try {
            List<MasterStateDto> list = masterBo.getStatesByCountry(countryId);
            String details = list.stream().map(MasterStateDto::getStateName).collect(Collectors.joining(", "));
            logger.info("States found [{}]: {}", list.size(), details);
            return list;
        } catch (Exception e) {
            logger.error("States fetch failed: {}", e.getMessage());
            throw e;
        }
    }

    // Cities
    public List<MasterCityDto> getCitiesByState(Integer stateId) {
        logger.info("Fetching cities for state ID: {}", stateId);
        try {
            List<MasterCityDto> list = masterBo.getCitiesByState(stateId);
            String details = list.stream().map(MasterCityDto::getCityName).collect(Collectors.joining(", "));
            logger.info("Cities found [{}]: {}", list.size(), details);
            return list;
        } catch (Exception e) {
            logger.error("Cities fetch failed: {}", e.getMessage());
            throw e;
        }
    }
}