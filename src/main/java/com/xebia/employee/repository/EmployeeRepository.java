package com.xebia.employee.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.xebia.employee.model.Employee;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String> {

	//"Spring Data MongoDB" (DEPENDENCY)BASICALLY CREATES THE QUERY AUTOMATICALLY AT RUNTIME SUCH AS FINDALL,SAVE,FINDBYID AND DELETE.
}