package com.example.task.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurer;
import org.springframework.ws.server.EndpointInterceptor;
import org.springframework.ws.soap.server.endpoint.interceptor.PayloadValidatingInterceptor;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

import java.util.List;


@EnableWs
@Configuration
public class WsConfig implements WsConfigurer {
    public static final String NAMESPACE = "http://example.com/credit";

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext ctx) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(ctx);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    @Bean(name = "creditCheck")
    public DefaultWsdl11Definition wsdl(XsdSchema schema) {
        var d = new DefaultWsdl11Definition();
        d.setPortTypeName("CreditCheckPort");
        d.setLocationUri("/ws");
        d.setTargetNamespace(NAMESPACE);
        d.setSchema(schema);
        return d;
    }

    @Bean
    public XsdSchema creditSchema() {
        return new SimpleXsdSchema(new ClassPathResource("xsd/credit.xsd"));
    }

    @Bean
    public Jaxb2Marshaller marshaller() {
        var m = new Jaxb2Marshaller();
        m.setContextPath("com.example.credit");
        return m;
    }

    @Override
    public void addInterceptors(List<EndpointInterceptor> interceptors) {
        var v = new PayloadValidatingInterceptor();
        v.setValidateRequest(true);
        v.setValidateResponse(false);
        v.setXsdSchema(creditSchema());
        interceptors.add(v);
    }
}
