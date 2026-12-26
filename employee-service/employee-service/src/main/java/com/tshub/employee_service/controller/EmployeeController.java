package com.tshub.employee_service.controller;

import com.tshub.employee_service.dto.ApiResponseDto;
import com.tshub.employee_service.dto.EmployeeDto;
import com.tshub.employee_service.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("api/employee")
@AllArgsConstructor
public class EmployeeController {
    final EmployeeService employeeService;


    public ResponseEntity<String> Rest(){
        return ResponseEntity.ok("success");
    }



    @PostMapping()
    public ResponseEntity<EmployeeDto> createDepartment(@RequestBody EmployeeDto employeeDto){
        return new ResponseEntity<> (employeeService.createEmployee(employeeDto), HttpStatus.CREATED);
    }


    @GetMapping("{id}")
    public ResponseEntity<ApiResponseDto> getEmployeeById(@PathVariable("id") Long id){
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

}
