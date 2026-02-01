package com.ltc.demoprojectonline.service;

import com.ltc.demoprojectonline.dto.request.EmployeeRequestDto;
import com.ltc.demoprojectonline.dto.response.EmployeeResponseDto;

import java.util.List;

public interface EmployeeService {

    EmployeeResponseDto createEmployee(EmployeeRequestDto employeeRequestDto);

    List<EmployeeResponseDto> getAllEmployees();

    EmployeeResponseDto getEmployee(String id);

    void deleteEmployee(String id);

    EmployeeResponseDto updateEmployee(String id, EmployeeRequestDto employeeRequestDto);


}

