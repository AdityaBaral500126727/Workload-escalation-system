package com.xebia.workload.model;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Document(collection = "workload")
public class Workload {

    @Id
    private String id;

    @NotNull
    private String employeeId;

    @NotNull
    private LocalDate date;

    @Min(0)
    private Integer assignedHours;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Integer getAssignedHours() {
        return assignedHours;
    }

    public void setAssignedHours(Integer assignedHours) {
        this.assignedHours = assignedHours;
    }
}