package com.tec.attendanceTracker.service;

import com.tec.attendanceTracker.dto.OfficeLocationDTO;

import java.util.List;

public interface OfficeLocationService {
    OfficeLocationDTO createLocation(OfficeLocationDTO dto);
    OfficeLocationDTO getLocationById(Long id);
    List<OfficeLocationDTO> getAllLocations();
    OfficeLocationDTO updateLocation(Long id, OfficeLocationDTO dto);
    void deleteLocation(Long id);
}
