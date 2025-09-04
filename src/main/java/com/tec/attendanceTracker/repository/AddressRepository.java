package com.tec.attendanceTracker.repository;


import com.tec.attendanceTracker.models.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
