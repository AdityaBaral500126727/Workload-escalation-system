package com.xebia.dashboard.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.xebia.common.enums.EscalationStatus;
import com.xebia.employee.repository.EmployeeRepository;
import com.xebia.escalation.repository.EscalationRepository;
import com.xebia.escalationaction.repository.EscalationActionRepository;
@Service
public class DashboardService {
    
    private final EmployeeRepository employeeRepository;
    private final EscalationRepository escalationRepository;
    private final EscalationActionRepository actionRepository;

    public DashboardService(
            EmployeeRepository employeeRepository,
            EscalationRepository escalationRepository,
            EscalationActionRepository actionRepository) {

        this.employeeRepository = employeeRepository;
        this.escalationRepository = escalationRepository;
        this.actionRepository = actionRepository;
    }

    public Map<String, Object> getDashboardSummary() {

        Map<String, Object> summary = new HashMap<>();

        summary.put(
                "totalEmployees",
                employeeRepository.count());

        summary.put(
                "openEscalations",
                escalationRepository.countByStatus(
                        EscalationStatus.OPEN));

        summary.put(
                "resolvedEscalations",
                escalationRepository.countByStatus(
                        EscalationStatus.RESOLVED));

        return summary;
    }
}