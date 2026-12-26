package com.tshub.department_service.repository;

import com.tshub.department_service.dto.DepartmentDto;
import com.tshub.department_service.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department,Long> {
    Optional<Department> findBydepartmentCode(String departmentCode);
}
