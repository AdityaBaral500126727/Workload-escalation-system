package com.xebia.workload.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.xebia.common.enums.EscalationStatus;
import com.xebia.employee.repository.EmployeeRepository;
import com.xebia.escalation.model.Escalation;
import com.xebia.escalation.repository.EscalationRepository;
import com.xebia.workload.model.Workload;
import com.xebia.workload.repository.WorkloadRepository;

@Service
public class WorkloadServiceImpl implements WorkloadService {

    private static final int CAPACITY_HOURS = 8;
    
    //REPOSITORIES OBJECT TO ACESS ALL THREE COLLECTIONS.
    private final WorkloadRepository workloadRepository;
    private final EmployeeRepository employeeRepository;
    private final EscalationRepository escalationRepository;

    public WorkloadServiceImpl(
            WorkloadRepository workloadRepository,
            EmployeeRepository employeeRepository,
            EscalationRepository escalationRepository) {

        this.workloadRepository = workloadRepository;
        this.employeeRepository = employeeRepository;	
        this.escalationRepository = escalationRepository;
    }

    @Override
    public Workload createWorkload(Workload workload) {

        employeeRepository.findById(workload.getEmployeeId())    //VERIFIES WITH EMPLOYEE COLLECTION IN MONGODB
                .orElseThrow(() ->
                        new RuntimeException(
                                "Employee not found"));

        Workload savedWorkload =
                workloadRepository.save(workload);

        //CALACULATES THE STREAK FOR WHEN THEN ASSIGNED HRS > CAPACITY HRS FOR EVERY DAY.
        int streak =
                calculateOverloadStreak(
                        workload.getEmployeeId());

        handleEscalation(      //METHOD FOR UPDATION OF STREAK.
                workload.getEmployeeId(),
                workload.getDate(),
                streak);

        return savedWorkload;
    }

    @Override
    public List<Workload> getAllWorkloads() {
        return workloadRepository.findAll();
    }

    @Override
    public List<Workload> getEmployeeWorkloads(
            String employeeId) {

        return workloadRepository
                .findByEmployeeIdOrderByDateDesc(
                        employeeId);
    }

   private int calculateOverloadStreak(  //FOR STREAK CALCULATION
            String employeeId) {

        List<Workload> workloads =
                workloadRepository
                        .findByEmployeeIdOrderByDateDesc(
                                employeeId);

        int streak = 0;

        for (Workload workload : workloads) {

            if (workload.getAssignedHours()
                    > CAPACITY_HOURS) {

                streak++;

            } else {

                break;
            }
        }

        return streak;
    }

    private void handleEscalation(
            String employeeId,
            java.time.LocalDate triggerDate,
            int streak) {
    	
    	Optional<Escalation> existingEscalation =
    	        escalationRepository
    	                .findByEmployeeIdAndStatus(
    	                        employeeId,
    	                        EscalationStatus.OPEN);

    	if (streak < 3 && existingEscalation.isPresent()) {

    	    Escalation escalation =
    	            existingEscalation.get();

    	    escalation.setStatus(
    	            EscalationStatus.RESOLVED);

    	    escalation.setReason(
    	            "Workload normalized");

    	    escalationRepository.save(
    	            escalation);

    	    return;
    	}

    	if (streak < 3) {
    	    return;
    	}

        
        //UPDATION OVERLOADED DAYS FOR EMPLOYEES ESCALATION COLLECTION. ALSO CHECK IF ESCALTION FOR THAT EMPLOYEE EXISTS.

        if (existingEscalation.isPresent()) {

            Escalation escalation =
                    existingEscalation.get();

            escalation.setConsecutiveDays(       //SETTER FOR ESCALTION MODEL.
                    streak);

            escalation.setReason(
                    "Overloaded for "
                            + streak
                            + " consecutive days");

            escalationRepository.save(
                    escalation);

            return;
        }
        //FOR NEW ESCALATION CREATION.

        Escalation escalation =
                new Escalation();

        escalation.setEmployeeId(
                employeeId);

        escalation.setTriggerDate(
                triggerDate);

        escalation.setConsecutiveDays(
                streak);

        escalation.setReason(
                "Overloaded for "
                        + streak
                        + " consecutive days");

        escalation.setStatus(
                EscalationStatus.OPEN);

        escalationRepository.save(
                escalation);
    }
}