package com.xebia.employee.model;

import org.springframework.data.annotation.Id;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Document(collection = "employee")
public class Employee {

    @Id
    private String id;

    @NotBlank(message = "Employee name is required")
    private String name;

    @Email(message = "Invalid email format")
    private String email;

    private String managerId = "MGR001";
    
    @NotNull(message = "Capacity hours is required")
    private Integer capacityHours = 8;
    
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getManagerId() {
        return managerId;
    }

    public void setManagerId(String managerId) {
        this.managerId = managerId;
    }
    public Integer getCapacityHours() {
        return capacityHours;
    }

    public void setCapacityHours(Integer capacityHours) {
        this.capacityHours = capacityHours;
    }
}