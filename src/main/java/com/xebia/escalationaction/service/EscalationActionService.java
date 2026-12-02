package com.xebia.escalationaction.service;

import java.util.List;

import com.xebia.escalationaction.model.EscalationAction;

public interface EscalationActionService {

    EscalationAction createAction(
            EscalationAction action);

    List<EscalationAction>
    getEscalationHistory(
            String escalationId);
}