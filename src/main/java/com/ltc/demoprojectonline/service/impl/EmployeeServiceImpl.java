package com.ltc.demoprojectonline.service.impl;

import com.ltc.demoprojectonline.dto.request.EmployeeRequestDto;
import com.ltc.demoprojectonline.dto.response.EmployeeResponseDto;
import com.ltc.demoprojectonline.mapper.EmployeeMapper;
import com.ltc.demoprojectonline.model.Employee;
import com.ltc.demoprojectonline.repo.EmployeeRepo;
import com.ltc.demoprojectonline.service.EmployeeService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepo employeeRepo;
    private final EmployeeMapper employeeMapper;

    @Override
    public EmployeeResponseDto createEmployee(EmployeeRequestDto employeeRequestDto) {
        Employee employee = employeeMapper.toEntity(employeeRequestDto);
        return employeeMapper.toDto(employeeRepo.save(employee));
    }

    @Override
    public List<EmployeeResponseDto> getAllEmployees() {
        return employeeMapper.toDtoList(employeeRepo.findAll());
    }

    @Override
    public EmployeeResponseDto getEmployee(String id) {
        return employeeMapper.toDto(employeeRepo.findById(id).orElseThrow(
                () -> new RuntimeException("Employee not found for this id :: " + id)
        ));
    }

    @Override
    public void deleteEmployee(String id) {
        employeeRepo.deleteById(id);
    }

    @Override
    public EmployeeResponseDto updateEmployee(String id, EmployeeRequestDto employeeRequestDto) {
        Employee employee = employeeMapper.toEntity(employeeRequestDto);
        employee.setId(id);
        return employeeMapper.toDto(employeeRepo.save(employee));
    }

    public List<EmployeeResponseDto> findByDepartmentId(String departmentId){
        List<Employee> employees = employeeRepo.findByDepartmentId(departmentId);
        employees.stream().map(employee -> employeeMapper.toDto(employee)).toList();
        return employeeMapper.toDtoList(employees);
    }

    public List<EmployeeResponseDto> findBySalaryGreaterThan(double salary){
        List<Employee> employees = employeeRepo.findBySalaryGreaterThan(salary);
        employees.stream().map(employee -> employeeMapper.toDto(employee)).toList();
        return employeeMapper.toDtoList(employees);
    }

    public List<EmployeeResponseDto> findByLocation(String location){
        List<Employee> employees = employeeRepo.findByLocation(location);
        employees.stream().map(employee -> employeeMapper.toDto(employee)).toList();
        return employeeMapper.toDtoList(employees);
    }

    public List<EmployeeResponseDto> findBySalaryBetween(double minSalary, double maxSalary){
        List<Employee> employees = employeeRepo.findBySalaryBetween(minSalary, maxSalary);
        employees.stream().map(employee -> employeeMapper.toDto(employee)).toList();
        return employeeMapper.toDtoList(employees);
    }
}
