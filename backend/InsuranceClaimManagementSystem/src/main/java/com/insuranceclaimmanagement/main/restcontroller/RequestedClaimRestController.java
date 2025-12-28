package com.insuranceclaimmanagement.main.restcontroller;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.insuranceclaimmanagement.main.dto.RequestedClaimDto;
import com.insuranceclaimmanagement.main.exception.InsuranceClaimException;
import com.insuranceclaimmanagement.main.service.RequestedClaimService;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/requestedclaim")
public class RequestedClaimRestController {

    @Autowired
    private RequestedClaimService requestedClaimService;

    // Submit
    @PostMapping("/submit")
    public RequestedClaimDto submitClaim(@RequestBody RequestedClaimDto dto) throws InsuranceClaimException {
        return requestedClaimService.submitClaim(dto);
    }

    // Verify (Updated with remarks and employeeId)
    @PutMapping("/verify/{id}")
    public RequestedClaimDto verifyClaim(
            @PathVariable int id, 
            @RequestParam Boolean paymentStatus, 
            @RequestParam Integer statusId,
            @RequestParam String remarks,
            @RequestParam Integer employeeId) throws InsuranceClaimException {
        return requestedClaimService.verifyClaim(id, paymentStatus, statusId, remarks, employeeId);
    }

    // Approve (Updated with remarks and adminId)
    @PutMapping("/approve/{id}")
    public RequestedClaimDto approveClaim(
            @PathVariable int id, 
            @RequestParam BigDecimal amount,
            @RequestParam Integer statusId,
            @RequestParam String remarks,
            @RequestParam Integer adminId) throws InsuranceClaimException {
        return requestedClaimService.approveClaim(id, amount, statusId, remarks, adminId);
    }

    // ByStatus
    @GetMapping("/listByStatus/{statusId}")
    public List<RequestedClaimDto> getByStatus(@PathVariable int statusId) throws InsuranceClaimException {
        return requestedClaimService.getClaimsByStatus(statusId);
    }

    // ByUser
    @GetMapping("/listByUser/{userId}")
    public List<RequestedClaimDto> getByUser(@PathVariable int userId) throws InsuranceClaimException {
        return requestedClaimService.getClaimsByUserId(userId);
    }

    // ListAll
    @GetMapping("/listAll")
    public List<RequestedClaimDto> listAll() throws InsuranceClaimException {
        return requestedClaimService.listAllClaims();
    }
    
    @PostMapping("/uploadProof")
    public ResponseEntity<?> uploadClaimProof(@RequestParam("file") org.springframework.web.multipart.MultipartFile file) {
        try {
            String uploadDir = "uploads/claims/";
            java.io.File folder = new java.io.File(uploadDir);
            if (!folder.exists()) folder.mkdirs();
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            java.nio.file.Path path = java.nio.file.Paths.get(uploadDir + fileName);
            java.nio.file.Files.copy(file.getInputStream(), path, java.nio.file.StandardCopyOption.REPLACE_EXISTING);

            return ResponseEntity.ok().body(java.util.Map.of("fileName", fileName));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("File upload failed");
        }
    }
}