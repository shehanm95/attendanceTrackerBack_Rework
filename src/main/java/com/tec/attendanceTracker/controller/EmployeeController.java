package com.tec.attendanceTracker.controller;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.tec.attendanceTracker.dto.EmployeeDTO;
import com.tec.attendanceTracker.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org. springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final ObjectMapper objectMapper;
    private final EmployeeService employeeService;




    // Create Employee
    @PostMapping(consumes = {"multipart/form-data"})
    public ResponseEntity<EmployeeDTO> createEmployee(
            @RequestPart("employee") String employeeJson,
            @RequestPart(value = "profilePicture", required = false) MultipartFile profilePicture) {


        try {
            EmployeeDTO employeeDTO = objectMapper.readValue(employeeJson, EmployeeDTO.class);
            employeeDTO.setProfilePicture(profilePicture);


            EmployeeDTO created = employeeService.createEmployee(employeeDTO);
            return ResponseEntity.ok(created);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid employee data: " + e.getMessage());
        }
    }

    // Get all Employees
    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    // Update Employee
    @PutMapping(value = "/{id}", consumes = {"multipart/form-data"})
    public ResponseEntity<EmployeeDTO> updateEmployee(
            @PathVariable Long id,
            @RequestPart("employee") String employeeJson,
            @RequestPart(value = "profilePicture", required = false) MultipartFile profilePicture) {

        try {
            EmployeeDTO employeeDTO = objectMapper.readValue(employeeJson, EmployeeDTO.class);
            employeeDTO.setProfilePicture(profilePicture);
            EmployeeDTO updated = employeeService.updateEmployee(id, employeeDTO);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid employee update data: " + e.getMessage());
        }
    }

    // Delete by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/images/{fileName:.+}")
    public ResponseEntity<Resource> getImage(
            @PathVariable String fileName) {

        return employeeService.getImage(fileName);
    }
}
