package com.tec.attendanceTracker.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OfficeLocationDTO {
    private Long id;
    private Double latitude;
    private Double longitude;
    private Integer officeRadius;
}
