package com.tec.attendanceTracker.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String personalPhone;
    private String personalEmail;
    private String emergencyContactName;
    private String emergencyContactPhone;
    private MultipartFile profilePicture;
    private AddressDTO permanentAddress;
    private AddressDTO currentAddress;
    private String profilePicturePath; // file name only

    // Official (view-only)
    private String officialEmail;
    private String officialPhone;
    private String designation;
    private String department;
}
