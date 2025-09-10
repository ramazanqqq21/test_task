package com.example.task;

import com.example.task.config.WsConfig;
import com.example.task.service.ScoreClient;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.ApplicationContext;
import org.springframework.ws.test.server.MockWebServiceClient;
import org.springframework.xml.transform.StringSource;
import reactor.core.publisher.Mono;

import static org.springframework.ws.test.server.RequestCreators.withPayload;
import static org.springframework.ws.test.server.ResponseMatchers.payload;
import static org.springframework.ws.test.server.ResponseMatchers.clientOrSenderFault;

@SpringBootTest
class SoapUnitTest {
    @Autowired ApplicationContext ctx;

    @MockitoBean
    ScoreClient scoreClient; // <— новый способ подмены

    @Test
    void xsdValidation_invalidIIN_soapFault() {
        var client = MockWebServiceClient.createClient(ctx);
        var req = new StringSource("""
      <cr:CreditCheckRequest xmlns:cr="%s">
        <cr:requestId>REQ-FAULT</cr:requestId>
        <cr:iin>123</cr:iin>
        <cr:firstName>A</cr:firstName>
        <cr:lastName>B</cr:lastName>
        <cr:amount>1000</cr:amount>
      </cr:CreditCheckRequest>
    """.formatted(WsConfig.NAMESPACE));
        client.sendRequest(withPayload(req)).andExpect(clientOrSenderFault());
    }

    @Test
    void happyPath_approved720() {
        Mockito.when(scoreClient.callScore(Mockito.any()))
                .thenReturn(Mono.just(new ScoreClient.ScoreResponse("REQ-OK", 720, "APPROVED", "ok")));

        var client = MockWebServiceClient.createClient(ctx);
        var req = new StringSource("""
      <cr:CreditCheckRequest xmlns:cr="%s">
        <cr:requestId>REQ-OK</cr:requestId>
        <cr:iin>900101300000</cr:iin>
        <cr:firstName>A</cr:firstName>
        <cr:lastName>B</cr:lastName>
        <cr:amount>150000</cr:amount>
      </cr:CreditCheckRequest>
    """.formatted(WsConfig.NAMESPACE));

        var expected = new StringSource("""
      <cr:CreditCheckResponse xmlns:cr="%s">
        <cr:requestId>REQ-OK</cr:requestId>
        <cr:decision>APPROVED</cr:decision>
        <cr:score>720</cr:score>
        <cr:comment>ok</cr:comment>
      </cr:CreditCheckResponse>
    """.formatted(WsConfig.NAMESPACE));

        client.sendRequest(withPayload(req)).andExpect(payload(expected));
    }
}
