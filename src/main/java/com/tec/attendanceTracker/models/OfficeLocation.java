package com.tec.attendanceTracker.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "office_location")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OfficeLocation {

    @Id
    private Long id;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    private Integer officeRadius;
}
