package com.example.task.service;

import com.example.credit.CreditCheckRequest;
import com.example.credit.CreditCheckResponse;
import com.example.task.DecisionType;
import org.springframework.stereotype.Service;

@Service
public class CreditDecisionService {
    public CreditCheckResponse build(CreditCheckRequest req, ScoreClient.ScoreResponse score) {
        CreditCheckResponse resp = new CreditCheckResponse();
        resp.setRequestId(req.getRequestId());
        resp.setScore(score.score());
        try {
            resp.setDecision(String.valueOf(DecisionType.valueOf(score.decision())));
        } catch (IllegalArgumentException ex) {
            resp.setDecision(String.valueOf(DecisionType.REJECTED));
        }
        if (score.reason() != null && !score.reason().isBlank()) {
            resp.setComment(score.reason());
        }
        return resp;
    }
}
