package com.tshub.department_service.mapper;

import com.tshub.department_service.dto.DepartmentDto;
import com.tshub.department_service.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface DepartmentMapper {

    @Mapping(target = "id", ignore = true)
    Department toEntity(DepartmentDto departmentDto);

    DepartmentDto toDto(Department department);
}
