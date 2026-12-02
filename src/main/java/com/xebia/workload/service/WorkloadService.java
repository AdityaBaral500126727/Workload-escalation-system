package com.xebia.workload.service;

import java.util.List;

import com.xebia.workload.model.Workload;

public interface WorkloadService {

    Workload createWorkload(Workload workload);

    List<Workload> getAllWorkloads();

    List<Workload> getEmployeeWorkloads(
            String employeeId
    );
}	