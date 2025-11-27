package com.example.hospitalManagment.repository;

import com.example.hospitalManagment.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department,Long> {
}
