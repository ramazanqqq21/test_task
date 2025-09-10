package com.example.task.ws;

import com.example.credit.CreditCheckRequest;
import com.example.credit.CreditCheckResponse;
import com.example.task.config.WsConfig;
import com.example.task.service.CreditDecisionService;
import com.example.task.service.ScoreClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Slf4j
@Endpoint
@RequiredArgsConstructor
public class CreditCheckEndpoint {
    private final ScoreClient scoreClient;
    private final CreditDecisionService decisionService;


    @PayloadRoot(namespace = WsConfig.NAMESPACE, localPart = "CreditCheckRequest")
    @ResponsePayload
    public CreditCheckResponse check(@RequestPayload CreditCheckRequest request) {
        log.info("[SOAP] CheckCredit requestId={} iin={}", request.getRequestId(), request.getIin());
        ScoreClient.ScoreResponse score = scoreClient.callScore(new ScoreClient.ScoreRequest(
                        request.getRequestId(), request.getIin(), request.getFirstName(), request.getLastName(), request.getAmount()))
                .timeout(Duration.ofSeconds(3))
                .onErrorResume(ex -> {
                    log.error("[SOAP] scoring call failed: {}", ex.toString());
                    return Mono.just(new ScoreClient.ScoreResponse(request.getRequestId(), 0, "REJECTED", "score service error"));
                })
                .block();


        assert score != null;
        CreditCheckResponse resp = decisionService.build(request, score);
        log.info("[SOAP] CheckCredit result id={} decision={} score={}", resp.getRequestId(), resp.getDecision(), resp.getScore());
        return resp;
    }
}