package com.insuranceclaimmanagement.main.restcontroller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insuranceclaimmanagement.main.dao.IUserFullReportProjection;
import com.insuranceclaimmanagement.main.dto.UserPolicyMappingDto;
import com.insuranceclaimmanagement.main.exception.InsuranceClaimException;
import com.insuranceclaimmanagement.main.service.UserPolicyMappingService;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/userpolicy")
public class UserPolicyMappingRestController {

    @Autowired
    private UserPolicyMappingService mappingService;

    // Add
    @PostMapping("/add")
    public UserPolicyMappingDto addMapping(@RequestBody UserPolicyMappingDto dto) throws InsuranceClaimException {
        return mappingService.addUserPolicyMapping(dto);
    }

    // Update
    @PostMapping("/update")
    public UserPolicyMappingDto updateMapping(@RequestBody UserPolicyMappingDto dto) throws InsuranceClaimException {
        return mappingService.updateUserPolicyMapping(dto);
    }

    // List
    @GetMapping("/list")
    public List<UserPolicyMappingDto> listMappings() throws InsuranceClaimException {
        return mappingService.listUserPolicyMappings();
    }

    // FindID
    @GetMapping("/findById/{id}")
    public Optional<UserPolicyMappingDto> findById(@PathVariable int id) throws InsuranceClaimException {
        return mappingService.findMappingById(id);
    }
    
    @GetMapping("/full-system-report")
    public List<IUserFullReportProjection> getFullSystemReport() throws InsuranceClaimException {
        return mappingService.getFullSystemReport();
    }
    
}