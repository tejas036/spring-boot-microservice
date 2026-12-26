package com.tshub.employee_service.service;

import com.tshub.employee_service.dto.ApiResponseDto;
import com.tshub.employee_service.dto.EmployeeDto;

public interface EmployeeService {

    EmployeeDto createEmployee(EmployeeDto employeeDto);

    ApiResponseDto getEmployeeById(Long id);
}
