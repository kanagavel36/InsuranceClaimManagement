package com.insuranceclaimmanagement.main.bo;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.insuranceclaimmanagement.main.dao.*;
import com.insuranceclaimmanagement.main.dto.*;

@Component
public class MasterBO {

	@Autowired
	private IMasterUserTypeDAO userTypeRepo;
	@Autowired
	private IMasterGenderDAO genderRepo;
	@Autowired
	private IMasterCountryDAO countryRepo;
	@Autowired
	private IMasterStateDAO stateRepo;
	@Autowired
	private IMasterCityDAO cityRepo;

	// UserTypes
	public List<MasterUserTypeDto> getAllUserTypes() {
		return userTypeRepo.findAll().stream().map(entity -> {
			MasterUserTypeDto dto = new MasterUserTypeDto();
			dto.setUserTypeId(entity.getUserTypeId());
			dto.setUserTypeName(entity.getUserTypeName());
			return dto;
		}).collect(Collectors.toList());
	}

	// Genders
	public List<MasterGenderDto> getAllGenders() {
		return genderRepo.findAll().stream().map(entity -> {
			MasterGenderDto dto = new MasterGenderDto();
			dto.setGenderId(entity.getGenderId());
			dto.setGenderName(entity.getGenderName());
			return dto;
		}).collect(Collectors.toList());
	}

	// Countries
	public List<MasterCountryDto> getAllCountries() {
		return countryRepo.findAll().stream().map(entity -> {
			MasterCountryDto dto = new MasterCountryDto();
			dto.setCountryId(entity.getCountryId());
			dto.setCountryName(entity.getCountryName());
			return dto;
		}).collect(Collectors.toList());
	}

	// States
	public List<MasterStateDto> getStatesByCountry(Integer countryId) {
		return stateRepo.findByCountry_CountryId(countryId).stream().map(entity -> {
			MasterStateDto dto = new MasterStateDto();
			dto.setStateId(entity.getStateId());
			dto.setStateName(entity.getStateName());
			dto.setCountryId(entity.getCountry() != null ? entity.getCountry().getCountryId() : null);
			return dto;
		}).collect(Collectors.toList());
	}

	// Cities
	public List<MasterCityDto> getCitiesByState(Integer stateId) {
		return cityRepo.findByState_StateId(stateId).stream().map(entity -> {
			MasterCityDto dto = new MasterCityDto();
			dto.setCityId(entity.getCityId());
			dto.setCityName(entity.getCityName());
			dto.setStateId(entity.getState() != null ? entity.getState().getStateId() : null);
			return dto;
		}).collect(Collectors.toList());
	}
}