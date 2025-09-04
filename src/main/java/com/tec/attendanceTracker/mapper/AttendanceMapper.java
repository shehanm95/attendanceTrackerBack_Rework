package com.tec.attendanceTracker.mapper;


import com.tec.attendanceTracker.dto.AttendanceDTO;
import com.tec.attendanceTracker.models.Attendance;
import com.tec.attendanceTracker.models.Employee;

public interface AttendanceMapper {

    AttendanceDTO toDto(Attendance attendance);

    Attendance toEntity(AttendanceDTO dto, Employee employee);

    void updateEntity(Attendance existing, AttendanceDTO dto);
}
