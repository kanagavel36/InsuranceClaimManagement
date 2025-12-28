package com.insuranceclaimmanagement.main.restcontroller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insuranceclaimmanagement.main.dto.*;
import com.insuranceclaimmanagement.main.service.MasterService;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/master")
public class MasterRestController {

	@Autowired
	private MasterService masterService;

	// UserTypes
	@GetMapping("/userTypes")
	public List<MasterUserTypeDto> getAllUserTypes() {
		return masterService.getAllUserTypes();
	}

	// Genders
	@GetMapping("/genders")
	public List<MasterGenderDto> getAllGenders() {
		return masterService.getAllGenders();
	}

	// Countries
	@GetMapping("/countries")
	public List<MasterCountryDto> getAllCountries() {
		return masterService.getAllCountries();
	}

	// States
	@GetMapping("/states/{countryId}")
	public List<MasterStateDto> getStatesByCountry(@PathVariable Integer countryId) {
		return masterService.getStatesByCountry(countryId);
	}

	// Cities
	@GetMapping("/cities/{stateId}")
	public List<MasterCityDto> getCitiesByState(@PathVariable Integer stateId) {
		return masterService.getCitiesByState(stateId);
	}
}