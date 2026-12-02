package com.xebia.workload.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.xebia.workload.model.Workload;
import com.xebia.workload.service.WorkloadService;

@RestController
@RequestMapping("/workloads")
public class WorkloadController {

    private final WorkloadService workloadService;

    public WorkloadController(
            WorkloadService workloadService) {

        this.workloadService = workloadService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Workload createWorkload(
            @RequestBody Workload workload) {

        return workloadService
                .createWorkload(workload);
    }

    @GetMapping
    public List<Workload> getAllWorkloads() {

        return workloadService
                .getAllWorkloads();
    }

    @GetMapping("/employee/{employeeId}")
    public List<Workload> getEmployeeWorkloads(
            @PathVariable String employeeId) {

        return workloadService
                .getEmployeeWorkloads(
                        employeeId);
    }
}