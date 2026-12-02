package com.xebia.escalationaction.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.xebia.escalationaction.model.EscalationAction;

@Repository
public interface EscalationActionRepository
        extends MongoRepository<EscalationAction, String> {

    List<EscalationAction>   //CUSTOM QUERY METHOD.
    findByEscalationIdOrderByActionDateDesc(
            String escalationId);
}