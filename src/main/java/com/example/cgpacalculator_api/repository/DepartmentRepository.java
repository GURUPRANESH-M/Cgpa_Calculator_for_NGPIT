package com.example.cgpacalculator_api.repository;

import com.example.cgpacalculator_api.model.Department;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends MongoRepository<Department,Long> {
    public Department findByDepartmentName(String department);
}
