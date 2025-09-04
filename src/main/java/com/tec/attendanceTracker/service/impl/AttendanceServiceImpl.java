package com.tec.attendanceTracker.service.impl;

import com.tec.attendanceTracker.dto.AttendanceDTO;
import com.tec.attendanceTracker.mapper.AttendanceMapper;
import com.tec.attendanceTracker.models.Attendance;
import com.tec.attendanceTracker.models.Employee;
import com.tec.attendanceTracker.models.OfficeLocation;
import com.tec.attendanceTracker.repository.AttendanceRepository;
import com.tec.attendanceTracker.repository.EmployeeRepository;
import com.tec.attendanceTracker.repository.OfficeLocationRepository;
import com.tec.attendanceTracker.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;
    private final AttendanceMapper attendanceMapper;
    private final OfficeLocationRepository officeLocationRepository;

    @Override
    public AttendanceDTO createAttendance(AttendanceDTO attendanceDTO) {
        // 1. Fetch employee
        Employee employee = employeeRepository.findById(attendanceDTO.getEmployeeId())
                .orElseThrow(() -> new RuntimeException(
                        "Employee not found with ID: " + attendanceDTO.getEmployeeId()));

        // 2. Fetch office location (we assume only one with ID 1)
        OfficeLocation office = officeLocationRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("Office location not set"));

        // 3. Check if employee already marked attendance today
        LocalDate today = LocalDate.now();
        boolean alreadyMarked = attendanceRepository.existsByEmployeeAndDate(employee, today);
        if (alreadyMarked) {
            throw new IllegalArgumentException("You have already marked attendance today.");
        }

        // 4. Check if user's coordinates are within office radius
        if (attendanceDTO.getLatitude() == null || attendanceDTO.getLongitude() == null) {
            throw new IllegalArgumentException("Location coordinates are required.");
        }

        double distance = calculateDistance(
                office.getLatitude(), office.getLongitude(),
                attendanceDTO.getLatitude(), attendanceDTO.getLongitude()
        );

        if (distance > office.getOfficeRadius()) {
            throw new IllegalArgumentException("You are not within the office area.");
        }

        // 5. Create and save attendance
        Attendance attendance = attendanceMapper.toEntity(attendanceDTO, employee);
        Attendance saved = attendanceRepository.save(attendance);

        return attendanceMapper.toDto(saved);
    }

    /**
     * Calculates distance between two coordinates in meters using Haversine formula.
     */
    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int EARTH_RADIUS = 6371000; // in meters

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS * c;
    }


    @Override
    public AttendanceDTO getAttendanceById(Long id) {
        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance not found with ID: " + id));
        return attendanceMapper.toDto(attendance);
    }

    @Override
    public List<AttendanceDTO> getAllAttendances() {
        return attendanceRepository.findAll().stream()
                .map(attendanceMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AttendanceDTO> getAttendancesByEmployeeId(Long employeeId) {
        return attendanceRepository.findByEmployeeId(employeeId).stream()
                .map(attendanceMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AttendanceDTO> getAttendancesByDate(LocalDate date) {
        return attendanceRepository.findByDate(date).stream()
                .map(attendanceMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AttendanceDTO> getAttendancesByEmployeeIdAndDate(Long employeeId, LocalDate date) {
        return attendanceRepository.findByEmployeeIdAndDate(employeeId, date).stream()
                .map(attendanceMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public AttendanceDTO updateAttendance(Long id, AttendanceDTO attendanceDTO) {
        Attendance existing = attendanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance not found with ID: " + id));

        Employee employee = employeeRepository.findById(attendanceDTO.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + attendanceDTO.getEmployeeId()));

        // Update entity using mapper
        attendanceMapper.updateEntity(existing, attendanceDTO);
        existing.setEmployee(employee); // Update employee reference if needed

        Attendance updated = attendanceRepository.save(existing);
        return attendanceMapper.toDto(updated);
    }

    @Override
    public void deleteAttendance(Long id) {
        if (!attendanceRepository.existsById(id)) {
            throw new RuntimeException("Attendance not found with ID: " + id);
        }
        attendanceRepository.deleteById(id);
    }
}
