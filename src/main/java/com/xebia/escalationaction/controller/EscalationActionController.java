package com.xebia.escalationaction.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.xebia.escalationaction.model.EscalationAction;
import com.xebia.escalationaction.service.EscalationActionService;

@RestController
@RequestMapping("/escalation-actions")
public class EscalationActionController {

    private final EscalationActionService
            escalationActionService;

    public EscalationActionController(
            EscalationActionService escalationActionService) {

        this.escalationActionService =
                escalationActionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EscalationAction createAction(
            @RequestBody EscalationAction action) {

        return escalationActionService
                .createAction(action);
    }

    @GetMapping("/{escalationId}")
    public List<EscalationAction>
    getEscalationHistory(
            @PathVariable String escalationId) {

        return escalationActionService
                .getEscalationHistory(
                        escalationId);
    }
}