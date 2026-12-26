package com.tshub.employee_service.mapping;

import com.tshub.employee_service.dto.EmployeeDto;
import com.tshub.employee_service.entity.Employee;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    Employee toEntity(EmployeeDto employeeDto);

    EmployeeDto toDto(Employee employee);
}
