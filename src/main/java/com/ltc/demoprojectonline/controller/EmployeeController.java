package com.ltc.demoprojectonline.controller;

import com.ltc.demoprojectonline.dto.request.DepartmentRequestDto;
import com.ltc.demoprojectonline.dto.request.EmployeeRequestDto;
import com.ltc.demoprojectonline.dto.response.DepartmentResponseDto;
import com.ltc.demoprojectonline.dto.response.EmployeeResponseDto;
import com.ltc.demoprojectonline.model.Employee;
import com.ltc.demoprojectonline.service.impl.DepartmentServiceImpl;
import com.ltc.demoprojectonline.service.impl.EmployeeServiceImpl;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
@AllArgsConstructor
@Tag(name = "Employee Controller", description = "Employee related operations")
public class EmployeeController {

    private final EmployeeServiceImpl employeeService;


    @PostMapping("/create")
    public ResponseEntity<EmployeeResponseDto> createDepartment(@RequestBody EmployeeRequestDto employeeRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createEmployee(employeeRequestDto));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<EmployeeResponseDto> getDepartment(@PathVariable String id){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployee(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EmployeeResponseDto> updateDepartment(@PathVariable String id, @RequestBody EmployeeRequestDto employeeRequestDto){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.updateEmployee(id, employeeRequestDto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable String id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.status(HttpStatus.OK).body("Employee deleted successfully");
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<EmployeeResponseDto>> getAllDepartments(){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getAllEmployees());
    }

    @GetMapping("/{departmentId}")
    public ResponseEntity<List<EmployeeResponseDto>> findByDepartmentId(@PathVariable String departmentId){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.findByDepartmentId(departmentId));
    }


}
