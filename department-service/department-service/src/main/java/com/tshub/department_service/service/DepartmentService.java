package com.tshub.department_service.service;

import com.tshub.department_service.dto.DepartmentDto;

public interface DepartmentService {

    DepartmentDto saveDepartment(DepartmentDto departmentDto);

    DepartmentDto getByDepartmentCode(String departmentCode);
}
