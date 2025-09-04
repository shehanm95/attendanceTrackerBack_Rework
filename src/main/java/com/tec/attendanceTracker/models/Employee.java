package com.tec.attendanceTracker.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "employees")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @Id
    private Long id;

    // Personal Information
    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    private String personalPhone;

    private String personalEmail;

    private String emergencyContactName;

    private String emergencyContactPhone;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "permanent_address_id")
    private Address permanentAddress;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "current_address_id")
    private Address currentAddress;


    private String profilePicturePath; // store image file name only

    // Official Information
    @Column(nullable = false)
    private String officialEmail;

    private String officialPhone;

    @Column(nullable = false)
    private String designation;

    @Column(nullable = false)
    private String department;
}
