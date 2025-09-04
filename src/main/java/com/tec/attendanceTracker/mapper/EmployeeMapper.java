package com.tec.attendanceTracker.mapper;


import com.tec.attendanceTracker.dto.EmployeeDTO;
import com.tec.attendanceTracker.models.Employee;

public interface EmployeeMapper {

    EmployeeDTO toDto(Employee employee);

    Employee toEntity(EmployeeDTO dto);

    void updateEntity(Employee existing, EmployeeDTO dto);
}
