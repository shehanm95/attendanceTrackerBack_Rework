package com.tec.attendanceTracker.service;

import com.tec.attendanceTracker.dto.AttendanceDTO;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceService {

    AttendanceDTO createAttendance(AttendanceDTO attendanceDTO);

    AttendanceDTO getAttendanceById(Long id);

    List<AttendanceDTO> getAllAttendances();

    List<AttendanceDTO> getAttendancesByEmployeeId(Long employeeId);

    List<AttendanceDTO> getAttendancesByDate(LocalDate date);

    List<AttendanceDTO> getAttendancesByEmployeeIdAndDate(Long employeeId, LocalDate date);

    AttendanceDTO updateAttendance(Long id, AttendanceDTO attendanceDTO);

    void deleteAttendance(Long id);
}
