package com.tec.attendanceTracker.repository;


import com.tec.attendanceTracker.models.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
