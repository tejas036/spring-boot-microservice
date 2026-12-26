package com.tshub.department_service.service.impl;

import com.tshub.department_service.dto.DepartmentDto;
import com.tshub.department_service.entity.Department;
import com.tshub.department_service.exception.DepartmentNotFoundException;
import com.tshub.department_service.repository.DepartmentRepository;
import com.tshub.department_service.service.DepartmentService;
import lombok.AllArgsConstructor;
import com.tshub.department_service.mapper.DepartmentMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ServiceImpl implements DepartmentService {

    final DepartmentRepository departmentRepository;
    final DepartmentMapper departmentMapper;
    @Override
    public DepartmentDto saveDepartment(DepartmentDto departmentDto) {
        System.out.println("Before Mapping DTO: " + departmentDto);
        Department department=departmentMapper.toEntity(departmentDto);
        System.out.println("After Mapping Entity: " + department);
        Department saveDepartment= departmentRepository.save(department);
        return departmentMapper.toDto(saveDepartment);
    }

    @Override
    public DepartmentDto getByDepartmentCode(String departmentCode) {
        Department department= departmentRepository
                              .findBydepartmentCode(departmentCode)
                               .orElseThrow(()->new DepartmentNotFoundException(
                                       "Department not found with code: " + departmentCode
                                   )
                               );
        return departmentMapper.toDto(department);
    }
}
