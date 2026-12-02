package com.xebia.escalationaction.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.xebia.common.enums.EscalationActionType;
import com.xebia.common.enums.EscalationStatus;
import com.xebia.escalation.model.Escalation;
import com.xebia.escalation.repository.EscalationRepository;
import com.xebia.escalationaction.model.EscalationAction;
import com.xebia.escalationaction.repository.EscalationActionRepository;

@Service
public class EscalationActionServiceImpl
        implements EscalationActionService {

    private final EscalationActionRepository actionRepository;
    private final EscalationRepository escalationRepository;

    public EscalationActionServiceImpl(
            EscalationActionRepository actionRepository,
            EscalationRepository escalationRepository) {

        this.actionRepository = actionRepository;
        this.escalationRepository = escalationRepository;
    }

    @Override
    public EscalationAction createAction(
            EscalationAction action) {

    	
    	//VERIFIES WITH ESCALATION ID  FROM ESCALATION COLLECTION.
        Escalation escalation =
                escalationRepository
                        .findById(
                                action.getEscalationId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Escalation not found"));

        action.setActionDate(
                LocalDate.now());

        if (action.getActionType()
                == EscalationActionType.REASSIGN_TASKS) {

            escalation.setStatus(
                    EscalationStatus.IN_PROGRESS);
        }

        if (action.getActionType()
                == EscalationActionType.REDUCE_SCOPE) {

            escalation.setStatus(
                    EscalationStatus.IN_PROGRESS);
        }

        if (action.getActionType()
                == EscalationActionType.RESOLVE_ESCALATION) {

            escalation.setStatus(
                    EscalationStatus.RESOLVED);
        }

        escalationRepository.save(
                escalation);

        return actionRepository.save(
                action);
    }

    @Override
    public List<EscalationAction>
    getEscalationHistory(
            String escalationId) {

        return actionRepository
                .findByEscalationIdOrderByActionDateDesc(
                        escalationId);
    }
}