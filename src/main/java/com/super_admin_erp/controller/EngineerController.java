package com.super_admin_erp.controller;

import com.super_admin_erp.config.AuthService;
import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.ApiResponse;
import com.super_admin_erp.dto.EngineerRegistrationDto;
import com.super_admin_erp.service.EngineerService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.super_admin_erp.model.Engineer;
import com.super_admin_erp.repository.EngineerRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/engineers")
public class EngineerController {
    
    private final EngineerService engineerService;
    private final DataSourceConfig dataSourceConfig;
    @Autowired
    private AuthService authService;

    @Autowired
    private EngineerRepository engineerRepository;
    
    @Autowired
    public EngineerController(EngineerService engineerService, DataSourceConfig dataSourceConfig) {
        this.engineerService = engineerService;
        this.dataSourceConfig = dataSourceConfig;
    }
    
    private void setDatabaseContextFromHeader(HttpServletRequest request) {
        String dbName = request.getHeader("X-DB-Name");
        if (dbName != null && !dbName.isEmpty()) {
            dataSourceConfig.registerNewDataSource(dbName);
            DatabaseContextHolder.setCurrentDb(dbName);
        }
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerEngineer(@RequestBody EngineerRegistrationDto registrationDto, HttpServletRequest request) {
        try {
            // Step 1: Register the user's credentials in the central database.
            // This is a separate method call to avoid duplication.
            engineerService.registerUserManagement(registrationDto);
            
            // Step 2: Save the engineer's details in the company-specific database.
            // This is another separate method call.
            engineerService.saveEngineerDetails(registrationDto);

            return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse("success", "Engineer registered successfully", null));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("error", e.getMessage(), null));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse("error", "Registration failed due to an internal error.", null));
        }
    }
    
    @GetMapping("/view-all")
    public ResponseEntity<List<Engineer>> getAllEngineers(HttpServletRequest request) {
        setDatabaseContextFromHeader(request);
        List<Engineer> engineers = engineerService.getAllEngineers();
        return ResponseEntity.ok(engineers);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Engineer> getEngineerById(@PathVariable String id, HttpServletRequest request) {
        setDatabaseContextFromHeader(request);
        Optional<Engineer> engineer = engineerService.getEngineerById(id);
        return engineer.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Engineer> updateEngineer(@PathVariable String id, @RequestBody EngineerRegistrationDto updatedEngineerDto, HttpServletRequest request) {
        setDatabaseContextFromHeader(request);
        try {
            Engineer updatedEngineer = engineerService.updateEngineer(id, updatedEngineerDto);
            return ResponseEntity.ok(updatedEngineer);
        } catch (RuntimeException e) {
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteEngineer(@PathVariable String id, HttpServletRequest request) {
        setDatabaseContextFromHeader(request);
        try {
            engineerService.deleteEngineer(id);
            return ResponseEntity.ok(new ApiResponse("success", "Engineer deleted successfully with ID: " + id, null));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse("error", "Error deleting engineer.", null));
        }
    }
    
    @GetMapping("/get-id")
    public ResponseEntity<String> getEngineerIdByEmail(@RequestParam String userEmail, HttpServletRequest request) {
        // 1. Set the database context (this method must be defined elsewhere in the class)
        setDatabaseContextFromHeader(request);

        try {
            // Normalize the email for the lookup
            String cleanedEmail = userEmail.trim().toLowerCase();

            // 2. Lookup the Engineer object
            Optional<Engineer> engineerOpt = engineerRepository.findByEmailIgnoreCase(cleanedEmail);

            if (engineerOpt.isPresent()) {
                // 3. Extract the ID from the found Engineer object
                String engineerId = engineerOpt.get().getId();
                return ResponseEntity.ok(engineerId);
            } else {
                // 4. Handle Not Found Case
                throw new RuntimeException("Engineer profile not found in company database.");
            }
        } catch (RuntimeException e) {
            // Catches the exception thrown above or any other runtime error
            return ResponseEntity.badRequest().body(e.getMessage());
        } finally {
            // Crucial: Clear the context after the operation is complete
            DatabaseContextHolder.clear();
        }
    }
}