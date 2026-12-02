//THIS IS JUST AN INTERFACE AND ALL ITS IMPLEMENTAION OR METHOD BLOCK IS DEFINED WITHIN OTHER CLASS OF SAME PACKAGE THAT IS "EmployeeServiceImp.java"

package com.xebia.employee.service;

import java.util.List;

import com.xebia.employee.model.Employee;

public interface EmployeeService {

    Employee createEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(String id);

    Employee updateEmployee(String id, Employee employee);

    String deleteEmployee(String id);
}