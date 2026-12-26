package com.tshub.employee_service.service.impl;

import com.tshub.employee_service.dto.ApiResponseDto;
import com.tshub.employee_service.dto.DepartmentDto;
import com.tshub.employee_service.dto.EmployeeDto;
import com.tshub.employee_service.entity.Employee;
import com.tshub.employee_service.exception.EmployeeNotFoundException;
import com.tshub.employee_service.mapping.EmployeeMapper;
import com.tshub.employee_service.repository.EmployeeRepository;
import com.tshub.employee_service.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    final EmployeeRepository employeeRepository;
    final EmployeeMapper employeeMapper;
//    final RestTemplate restTemplate;
//    final WebClient webClient;
    final ApiClient apiClient;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee= employeeMapper.toEntity(employeeDto);
        Employee saveEmployee= employeeRepository.save(employee);
        return employeeMapper.toDto(saveEmployee);
    }

    @Override
    public ApiResponseDto getEmployeeById(Long id) {
        Employee employee= employeeRepository.findById(id)
                .orElseThrow(()->new EmployeeNotFoundException("not found id"));

//        ResponseEntity<DepartmentDto> responseEntity = restTemplate.getForEntity("http://localhost:8081/api/departments/" + employee.getDepartmentCode(),
//                DepartmentDto.class);
//
//        DepartmentDto departmentDto = responseEntity.getBody();

//        DepartmentDto departmentDto=  webClient.get()
//                                        .uri("http://localhost:8081/api/departments/" + employee.getDepartmentCode())
//                                        .retrieve()
//                                        .bodyToMono(DepartmentDto.class)
//                                        .block();


           DepartmentDto departmentDto= apiClient.getBydepartmentCode(employee.getDepartmentCode());

        // Step 4: Convert Employee entity to EmployeeDto
        EmployeeDto employeeDto = employeeMapper.toDto(employee);

        return new ApiResponseDto( employeeDto,departmentDto);
    }
}
