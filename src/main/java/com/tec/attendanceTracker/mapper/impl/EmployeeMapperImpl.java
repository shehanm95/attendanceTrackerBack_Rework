package com.tec.attendanceTracker.mapper.impl;


import com.tec.attendanceTracker.dto.AddressDTO;
import com.tec.attendanceTracker.dto.EmployeeDTO;
import com.tec.attendanceTracker.mapper.AddressMapper;
import com.tec.attendanceTracker.mapper.EmployeeMapper;
import com.tec.attendanceTracker.models.Address;
import com.tec.attendanceTracker.models.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component

public class EmployeeMapperImpl implements EmployeeMapper {

    @Autowired
    @Lazy
    private AddressMapper addressMapper;

    @Override
    public EmployeeDTO toDto(Employee employee) {
        if (employee == null) return null;

        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setPersonalPhone(employee.getPersonalPhone());
        dto.setPersonalEmail(employee.getPersonalEmail());
        dto.setEmergencyContactName(employee.getEmergencyContactName());
        dto.setEmergencyContactPhone(employee.getEmergencyContactPhone());

        dto.setPermanentAddress(addressMapper.toDto(employee.getPermanentAddress()));
        dto.setCurrentAddress(addressMapper.toDto(employee.getCurrentAddress()));

        dto.setProfilePicturePath(employee.getProfilePicturePath());

        dto.setOfficialEmail(employee.getOfficialEmail());
        dto.setOfficialPhone(employee.getOfficialPhone());
        dto.setDesignation(employee.getDesignation());
        dto.setDepartment(employee.getDepartment());

        return dto;
    }

    @Override
    public Employee toEntity(EmployeeDTO dto) {
        if (dto == null) return null;

        Employee employee = new Employee();
        employee.setId(dto.getId());
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setPersonalPhone(dto.getPersonalPhone());
        employee.setPersonalEmail(dto.getPersonalEmail());
        employee.setEmergencyContactName(dto.getEmergencyContactName());
        employee.setEmergencyContactPhone(dto.getEmergencyContactPhone());

        employee.setPermanentAddress(addressMapper.toEntity(dto.getPermanentAddress()));
        employee.setCurrentAddress(addressMapper.toEntity(dto.getCurrentAddress()));

        employee.setProfilePicturePath(dto.getProfilePicturePath());

        employee.setOfficialEmail(dto.getOfficialEmail());
        employee.setOfficialPhone(dto.getOfficialPhone());
        employee.setDesignation(dto.getDesignation());
        employee.setDepartment(dto.getDepartment());

        return employee;
    }

    @Override
    public void updateEntity(Employee existing, EmployeeDTO dto) {
        if (existing == null || dto == null) return;

        if(dto.getProfilePicture() == null){
            dto.setProfilePicturePath(existing.getProfilePicturePath());
        }

        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        existing.setPersonalPhone(dto.getPersonalPhone());
        existing.setPersonalEmail(dto.getPersonalEmail());
        existing.setEmergencyContactName(dto.getEmergencyContactName());
        existing.setEmergencyContactPhone(dto.getEmergencyContactPhone());


        if (dto.getPermanentAddress() != null) {
            if (existing.getPermanentAddress() == null) {
                existing.setPermanentAddress(new Address());
            }
            addressMapper.updateEntity(existing.getPermanentAddress(), dto.getPermanentAddress());
        }

        if (dto.getCurrentAddress() != null) {
            if (existing.getCurrentAddress() == null) {
                existing.setCurrentAddress(new Address());
            }
            addressMapper.updateEntity(existing.getCurrentAddress(), dto.getCurrentAddress());
        }

        existing.setProfilePicturePath(dto.getProfilePicturePath());
        // Don’t update officialEmail/officialPhone here (system-managed)
    }
}
