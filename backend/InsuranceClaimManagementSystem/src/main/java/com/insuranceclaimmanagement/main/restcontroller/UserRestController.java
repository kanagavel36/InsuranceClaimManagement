package com.insuranceclaimmanagement.main.restcontroller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.insuranceclaimmanagement.main.dto.UsersDto;
import com.insuranceclaimmanagement.main.exception.InsuranceClaimException;
import com.insuranceclaimmanagement.main.service.UserService;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/user")
public class UserRestController {

	private static final Logger auditLogger = LoggerFactory.getLogger("LoginLogger");

	@Autowired
    private UserService userService;

    // Get
    @GetMapping("/withDetails")
    public Optional<UsersDto> getUserWithDetails(@RequestParam Integer userId) throws InsuranceClaimException {
        return userService.getUserWithDetails(userId);
    }

    // Add
    @PostMapping("/addUser")
    public UsersDto addUser(@RequestBody UsersDto usersDto) throws InsuranceClaimException {
        return userService.addUser(usersDto);
    }

    // Update
    @PutMapping("/updateUser")
    public UsersDto updateUser(@RequestBody UsersDto usersDto) throws InsuranceClaimException {
        return userService.updateUser(usersDto);
    }

    // List
    @GetMapping("/allWithDetails")
    public List<UsersDto> getAllUsersWithDetails() throws InsuranceClaimException {
        return userService.getAllUsersWithDetails();
    }  
    
    // LoginLog
    @PostMapping("/log-login")
    public void logLogin(@RequestBody Map<String, String> data) {
        String email = data.get("email");
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        auditLogger.info("User '{}' Logged IN at {}", email, time);
    }

    // LogoutLog
    @PostMapping("/log-logout")
    public void logLogout(@RequestBody Map<String, String> data) {
        String email = data.get("email");
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        auditLogger.info("User '{}' Logged OUT at {}", email, time);
    }
    
    @PostMapping("/uploadProfile")
    public ResponseEntity<?> uploadProfileImage(@RequestParam("file") org.springframework.web.multipart.MultipartFile file, 
                                                @RequestParam("userId") Integer userId) {
        try {
            String uploadDir = "uploads/profile_pics/";
            java.io.File folder = new java.io.File(uploadDir);
            if (!folder.exists()) folder.mkdirs();

            String fileName = userId + "_" + file.getOriginalFilename();
            java.nio.file.Path path = java.nio.file.Paths.get(uploadDir + fileName);

            java.nio.file.Files.copy(file.getInputStream(), path, java.nio.file.StandardCopyOption.REPLACE_EXISTING);

            userService.updateUserProfilePic(userId, fileName);

            return ResponseEntity.ok().body(java.util.Map.of("message", "Profile updated", "imageUrl", fileName));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
    
}