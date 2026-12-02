package com.xebia.employee.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.xebia.common.exception.ResourceNotFoundException;
import com.xebia.employee.model.Employee;
import com.xebia.employee.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(String id) {

        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with id: " + id));
    }

    @Override
    public Employee updateEmployee(String id, Employee employee) {

        Employee existingEmployee = getEmployeeById(id);

        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());

        return employeeRepository.save(existingEmployee);
    }

    @Override
    public String deleteEmployee(String id) {

        Employee employee = getEmployeeById(id);

        String employeeName = employee.getName();

        employeeRepository.delete(employee);

        return "Employee '" + employeeName + "' deleted successfully";
    }
}