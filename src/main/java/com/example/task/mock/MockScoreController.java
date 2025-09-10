package com.example.task.mock;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
public class MockScoreController {

    @PostMapping(path = "/api/score", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> score(@RequestBody Map<String, Object> body) {
        log.info("MOCK /api/score body={}", body);

        String iin = String.valueOf(body.getOrDefault("iin", "")).trim();
        long amount = ((Number) body.getOrDefault("amount", 0)).longValue();

        int score = iin.endsWith("000000") ? 720 : 580;
        System.out.println(iin);
        String decision = (score >= 650 && amount <= 2_000_000L) ? "APPROVED" : "REJECTED";
        String reason = decision.equals("APPROVED") ? "ok" : "low score or amount too high";

        return Map.of(
                "requestId", String.valueOf(body.getOrDefault("requestId", "")),
                "score", score,
                "decision", decision,
                "reason", reason
        );
    }
}