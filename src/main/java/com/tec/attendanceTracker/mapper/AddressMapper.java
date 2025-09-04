package com.tec.attendanceTracker.mapper;

import com.tec.attendanceTracker.dto.AddressDTO;
import com.tec.attendanceTracker.models.Address;



public interface AddressMapper {

    AddressDTO toDto(Address address);

    Address toEntity(AddressDTO dto);

    void updateEntity(Address existing, AddressDTO updatedDto);
}
