package com.example.task;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;


import static org.assertj.core.api.Assertions.assertThat;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class WsdlSmokeTest {
    @LocalServerPort int port;
    @Autowired TestRestTemplate rest;


    @Test
    void wsdl_is_served() {
        String body = rest.getForObject("http://localhost:"+port+"/ws/creditCheck.wsdl", String.class);
        assertThat(body).contains("definitions").contains("CreditCheckPort");
    }
}