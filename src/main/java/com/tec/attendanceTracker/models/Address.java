package com.tec.attendanceTracker.models;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "addresses")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    @Id
    private Long id;

    private String street;
    private String city;

    private String state;

    private String postalCode;

    @OneToOne(mappedBy = "permanentAddress")
    @JsonIgnore
    private Employee permanentAddressEmployee;

    @OneToOne(mappedBy = "currentAddress")
    @JsonIgnore
    private Employee currentAddressEmployee;



}

