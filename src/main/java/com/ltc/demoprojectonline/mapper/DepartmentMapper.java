package com.ltc.demoprojectonline.mapper;

import com.ltc.demoprojectonline.dto.request.DepartmentRequestDto;
import com.ltc.demoprojectonline.dto.response.DepartmentResponseDto;
import com.ltc.demoprojectonline.model.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {
    @Mapping(target = "id", ignore = true)
    Department toEntity(DepartmentRequestDto departmentRequestDto);

    DepartmentResponseDto toDto(Department department);

    List<DepartmentResponseDto> toDtoList(List<Department> departments);

    @Mapping(target = "id", ignore = true)
    void updateEntity(@MappingTarget Department department, DepartmentRequestDto departmentRequestDto);
}
