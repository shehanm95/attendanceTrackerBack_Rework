package com.tec.attendanceTracker.controller;

import com.tec.attendanceTracker.dto.OfficeLocationDTO;
import com.tec.attendanceTracker.service.OfficeLocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/v1/office-location")
@RequiredArgsConstructor
public class OfficeLocationController {

    private final OfficeLocationService service;

    @PostMapping
    public OfficeLocationDTO createLocation(@RequestBody OfficeLocationDTO dto) {
        return service.createLocation(dto);
    }

    @GetMapping("/{id}")
    public OfficeLocationDTO getLocationById(@PathVariable Long id) {
        return service.getLocationById(id);
    }

    @GetMapping
    public List<OfficeLocationDTO> getAllLocations() {
        return service.getAllLocations();
    }

    @PutMapping("/{id}")
    public OfficeLocationDTO updateLocation(@PathVariable Long id, @RequestBody OfficeLocationDTO dto) {
        return service.updateLocation(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteLocation(@PathVariable Long id) {
        service.deleteLocation(id);
    }
}
