package com.tshub.employee_service.service.impl;

import com.tshub.employee_service.dto.DepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="department-service")
public interface ApiClient {

    @GetMapping("api/departments/{department-code}")
    DepartmentDto getBydepartmentCode(@PathVariable("department-code") String departmentCode);
}
