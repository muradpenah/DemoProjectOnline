package com.ltc.demoprojectonline.repo;

import com.ltc.demoprojectonline.model.Department;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface DepartmentRepo extends MongoRepository<Department, String> {

    List<Department> findByName(String name);
    List<Department> findByAddress(String address);

}
