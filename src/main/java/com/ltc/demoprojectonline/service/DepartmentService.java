package com.ltc.demoprojectonline.service;

import com.ltc.demoprojectonline.dto.request.DepartmentRequestDto;
import com.ltc.demoprojectonline.dto.response.DepartmentResponseDto;

import java.util.List;

public interface DepartmentService {
    DepartmentResponseDto createDepartment(DepartmentRequestDto departmentRequestDto);
    DepartmentResponseDto getDepartment(String id);
    DepartmentResponseDto updateDepartment(String id, DepartmentRequestDto departmentRequestDto);
    void deleteDepartment(String id);
    List<DepartmentResponseDto> getAllDepartments();
}
