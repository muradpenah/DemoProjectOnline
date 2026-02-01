package com.ltc.demoprojectonline.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponseDto {
    private String id;
    private String name;
    private String location;
    private double salary;
    private String departmentId;
}
