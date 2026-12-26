package com.tshub.department_service.controller;

import com.tshub.department_service.dto.DepartmentDto;
import com.tshub.department_service.service.DepartmentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/departments")
@AllArgsConstructor
public class DepartmentController {

    final DepartmentService  departmentService;
    @GetMapping()
    public ResponseEntity<String> Home(){
        return ResponseEntity.ok("Hello World");
    }


    @PostMapping()
    public ResponseEntity<DepartmentDto> createDepartment(@RequestBody DepartmentDto departmentDto){
      return new ResponseEntity<> (departmentService.saveDepartment(departmentDto), HttpStatus.CREATED);
    }


    @GetMapping("{department-code}")
    public ResponseEntity<DepartmentDto> getBydepartmentCode(@PathVariable("department-code") String departmentCode){
        return ResponseEntity.ok(departmentService.getByDepartmentCode(departmentCode));
    }

}
