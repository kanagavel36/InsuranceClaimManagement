package com.insuranceclaimmanagement.main.restcontroller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insuranceclaimmanagement.main.dao.IPolicySummaryProjection;
import com.insuranceclaimmanagement.main.dto.PolicyDto;
import com.insuranceclaimmanagement.main.exception.InsuranceClaimException;
import com.insuranceclaimmanagement.main.service.PolicyService;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/policy")
public class PolicyRestController {

    @Autowired
    private PolicyService policyService;

    // Add
    @PostMapping("/add")
    public PolicyDto addPolicy(@RequestBody PolicyDto dto) throws InsuranceClaimException {
        return policyService.addPolicy(dto);
    }

    // List
    @GetMapping("/list")
    public List<PolicyDto> listPolicy() throws InsuranceClaimException {
        return policyService.listPolicy();
    }

    // FindID
    @GetMapping("/findById/{id}")
    public Optional<PolicyDto> findPolicy(@PathVariable int id) throws InsuranceClaimException {
        return policyService.findPolicyById(id);
    }

    // FindName
    @GetMapping("/findByName")
    public Optional<PolicyDto> findPolicy(@RequestParam String name) throws InsuranceClaimException {
        return policyService.findPolicyByName(name);
    }

    // Update
    @PostMapping("/update")
    public PolicyDto updatePolicy(@RequestBody PolicyDto dto) throws InsuranceClaimException {
        return policyService.updatePolicy(dto);
    }

    // ListActive
    @GetMapping("/listActive")
    public List<PolicyDto> listActivePolicies() throws InsuranceClaimException {
        return policyService.listActivePolicies();
    }

    // HighestCoverage
    @GetMapping("/highestCoverage")
    public Optional<PolicyDto> getPolicyWithHighestCoverage() throws InsuranceClaimException {
        return policyService.getPolicyWithHighestCoverage();
    }

    // ListSummary
    @GetMapping("/listSummary")
    public List<IPolicySummaryProjection> listPolicySummary() throws InsuranceClaimException {
        return policyService.listPolicySummaries();
    }

    // CountByStatus
    @GetMapping("/countByStatus")
    public List<Object[]> getPolicyCountByActiveStatus() throws InsuranceClaimException {
        return policyService.getPolicyCountByActiveStatus();
    }

    // Stats
    @GetMapping("/coverageStats")
    public List<Object[]> getCoverageStatistics() throws InsuranceClaimException {
        return policyService.getCoverageStatistics();
    }

    // FilterCoverage
    @GetMapping("/coverageGreaterThan")
    public List<PolicyDto> getPoliciesWithCoverageGreaterThan(@RequestParam Double amount)
            throws InsuranceClaimException {
        return policyService.getPoliciesWithCoverageGreaterThan(amount);
    }
}