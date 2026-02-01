package com.ltc.demoprojectonline.repo;

import com.ltc.demoprojectonline.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface EmployeeRepo extends MongoRepository<Employee, String> {

    List<Employee> findByDepartmentId(String departmentId);

    List<Employee> findBySalaryGreaterThan(double salary);

    List<Employee> findByLocation(String location);

    List<Employee> findBySalaryBetween(double minSalary, double maxSalary);



}
