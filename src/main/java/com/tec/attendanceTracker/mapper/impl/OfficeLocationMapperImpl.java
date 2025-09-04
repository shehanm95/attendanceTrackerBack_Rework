package com.tec.attendanceTracker.mapper.impl;

import com.tec.attendanceTracker.dto.OfficeLocationDTO;
import com.tec.attendanceTracker.mapper.OfficeLocationMapper;
import com.tec.attendanceTracker.models.OfficeLocation;
import org.springframework.stereotype.Component;

@Component
public class OfficeLocationMapperImpl implements OfficeLocationMapper {

    @Override
    public OfficeLocationDTO toDto(OfficeLocation officeLocation) {
        if (officeLocation == null) return null;

        OfficeLocationDTO dto = new OfficeLocationDTO();
        dto.setId(officeLocation.getId());
        dto.setLatitude(officeLocation.getLatitude());
        dto.setLongitude(officeLocation.getLongitude());
        dto.setOfficeRadius(officeLocation.getOfficeRadius());
        return dto;
    }

    @Override
    public OfficeLocation toEntity(OfficeLocationDTO dto) {
        if (dto == null) return null;

        OfficeLocation entity = new OfficeLocation();
        entity.setId(dto.getId());
        entity.setLatitude(dto.getLatitude());
        entity.setLongitude(dto.getLongitude());
        entity.setOfficeRadius(dto.getOfficeRadius());
        return entity;
    }

    @Override
    public void updateEntity(OfficeLocation existing, OfficeLocationDTO dto) {
        if (existing == null || dto == null) return;
        existing.setLatitude(dto.getLatitude());
        existing.setLongitude(dto.getLongitude());
        existing.setOfficeRadius(dto.getOfficeRadius());
    }
}
