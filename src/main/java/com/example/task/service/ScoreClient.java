package com.example.task.service;

import com.example.task.config.ScoringProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class ScoreClient {
    private final WebClient webClient;
    private final ScoringProperties props;

    public Mono<ScoreResponse> callScore(ScoreRequest req) {
        log.info("[ScoreClient] POST {}{} id={} iin={} amount={}", props.getBaseUrl(), props.getPath(), req.requestId(), req.iin(), req.amount());
        return webClient.post()
                .uri(props.getPath())
                .bodyValue(req)
                .retrieve()
                .bodyToMono(ScoreResponse.class)
                .doOnNext(r -> log.info("[ScoreClient] <-- decision={} score={} reason={}", r.decision(), r.score(), r.reason()))
                .doOnError(e -> log.error("[ScoreClient] ERROR {}", e.toString()));
    }

    public record ScoreResponse(String requestId, int score, String decision, String reason) {}
    public record ScoreRequest(String requestId, String iin, String firstName, String lastName, BigDecimal amount) {}
}
