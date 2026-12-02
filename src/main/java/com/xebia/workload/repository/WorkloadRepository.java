package com.xebia.workload.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.xebia.workload.model.Workload;

public interface WorkloadRepository
        extends MongoRepository<Workload, String> {

    List<Workload>
    findByEmployeeIdOrderByDateDesc(
            String employeeId
    );
}