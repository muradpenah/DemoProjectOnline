package com.ltc.demoprojectonline.service.impl;

import com.ltc.demoprojectonline.dto.request.DepartmentRequestDto;
import com.ltc.demoprojectonline.dto.response.DepartmentResponseDto;
import com.ltc.demoprojectonline.mapper.DepartmentMapper;
import com.ltc.demoprojectonline.model.Department;
import com.ltc.demoprojectonline.repo.DepartmentRepo;
import com.ltc.demoprojectonline.service.DepartmentService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepo departmentRepo;
    private final DepartmentMapper departmentMapper;

    @Override
    public DepartmentResponseDto createDepartment(DepartmentRequestDto departmentRequestDto) {
        Department department = departmentMapper.toEntity(departmentRequestDto);
        return departmentMapper.toDto(departmentRepo.save(department));
    }

    @Override
    public DepartmentResponseDto getDepartment(String id) {
        return departmentMapper.toDto(departmentRepo.findById(id).orElseThrow(
                () -> new RuntimeException("Department not found for this id :: " + id)
        ));
    }

    @Override
    public DepartmentResponseDto updateDepartment(String id, DepartmentRequestDto departmentRequestDto) {
        Department department = departmentMapper.toEntity(departmentRequestDto);
        department.setId(id);
        return departmentMapper.toDto(departmentRepo.save(department));
    }

    @Override
    public void deleteDepartment(String id) {
        departmentRepo.deleteById(id);
    }

    @Override
    public List<DepartmentResponseDto> getAllDepartments() {
        return departmentMapper.toDtoList(departmentRepo.findAll());
    }
}
