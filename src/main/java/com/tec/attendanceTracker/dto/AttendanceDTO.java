package com.tec.attendanceTracker.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttendanceDTO {

    private Long id;

    private Long employeeId; // Reference by ID only

    private LocalDate date;

    private LocalTime time;

    private Double latitude;

    private Double longitude;
}