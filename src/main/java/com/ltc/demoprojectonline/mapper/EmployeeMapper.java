package com.ltc.demoprojectonline.mapper;

import com.ltc.demoprojectonline.dto.request.EmployeeRequestDto;
import com.ltc.demoprojectonline.dto.response.EmployeeResponseDto;
import com.ltc.demoprojectonline.model.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    @Mapping(target = "id", ignore = true)
    Employee toEntity(EmployeeRequestDto employeeRequestDto);

    EmployeeResponseDto toDto(Employee employee);

    List<EmployeeResponseDto> toDtoList(List<Employee> employees);

    @Mapping(target = "id", ignore = true)
    void updateEntity(@MappingTarget Employee employee, EmployeeRequestDto employeeRequestDto);


}
