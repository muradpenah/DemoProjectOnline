package com.ltc.demoprojectonline.controller;

import com.ltc.demoprojectonline.dto.request.DepartmentRequestDto;
import com.ltc.demoprojectonline.dto.response.DepartmentResponseDto;
import com.ltc.demoprojectonline.service.DepartmentService;
import com.ltc.demoprojectonline.service.impl.DepartmentServiceImpl;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
@AllArgsConstructor
@Tag(name = "Department Controller", description = "Department related operations")
public class DepartmentController {
    private final DepartmentServiceImpl departmentService;

    @PostMapping("/create")
    public ResponseEntity<DepartmentResponseDto> createDepartment(@RequestBody DepartmentRequestDto departmentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(departmentService.createDepartment(departmentRequestDto));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<DepartmentResponseDto> getDepartment(@PathVariable String id){
        return ResponseEntity.status(HttpStatus.OK).body(departmentService.getDepartment(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<DepartmentResponseDto> updateDepartment(@PathVariable String id, @RequestBody DepartmentRequestDto departmentRequestDto){
        return ResponseEntity.status(HttpStatus.OK).body(departmentService.updateDepartment(id, departmentRequestDto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable String id){
        departmentService.deleteDepartment(id);
        return ResponseEntity.status(HttpStatus.OK).body("Department deleted successfully");
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<DepartmentResponseDto>> getAllDepartments(){
        return ResponseEntity.status(HttpStatus.OK).body(departmentService.getAllDepartments());
    }
}

