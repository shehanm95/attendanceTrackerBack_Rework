package com.tec.attendanceTracker.mapper;

import com.tec.attendanceTracker.dto.OfficeLocationDTO;
import com.tec.attendanceTracker.models.OfficeLocation;

public interface OfficeLocationMapper {
    OfficeLocationDTO toDto(OfficeLocation officeLocation);
    OfficeLocation toEntity(OfficeLocationDTO dto);
    void updateEntity(OfficeLocation existing, OfficeLocationDTO dto);
}
