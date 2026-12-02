package com.xebia.escalation.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.xebia.common.enums.EscalationStatus;
import com.xebia.escalation.model.Escalation;

public interface EscalationRepository
        extends MongoRepository<Escalation, String> {

    Optional<Escalation>   
    findByEmployeeIdAndStatus(
            String employeeId,
            EscalationStatus status
    );
    long countByStatus(
            EscalationStatus status);
}

//CUSTOM QUERY : STRING INERTPRET IT AS FIND ESCALATION
// WHERE employeeId = ?
//AND status = ?