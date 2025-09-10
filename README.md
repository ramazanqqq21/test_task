
Проект выполнил не полностью


какие ссылки использовать при выполнений

https://www.baeldung.com/jaxb

https://docs.spring.io/spring-ws/site/reference/html/why-contract-first.html

https://www.mojohaus.org/jaxb2-maven-plugin/Documentation/v2.2/example_xjc_basic.html

https://www.mojohaus.org/jaxb2-maven-plugin/Documentation/v2.4/


https://www.youtube.com/watch?v=3I_-oRLTrHU&t=912s

https://www.youtube.com/watch?v=J8PzYe5sYlQ&t=539s

https://stackoverflow.com/questions/75825235/spring-boot-3-0-4-webflux-having-415-unsupported-media-type/75827535#75827535

https://stackoverflow.com/questions/66580186/is-there-any-maven-plugin-for-jaxb-3-0-jakarta-ee-9

https://stackoverflow.com/questions/66580186/is-there-any-maven-plugin-for-jaxb-3-0-jakarta-ee-9




Были проблемы с подключением jaxb плагина, так как он устарел, с 17 версии говорила jakarta перешли, но у меня
не получилось установить зависимость, пришлось искать на стэк оверфлоу:

[//]: # (				<groupId>org.jvnet.jaxb</groupId>)

[//]: # (				<artifactId>jaxb-maven-plugin</artifactId>)

[//]: # (				<version>4.0.8</version>)
https://stackoverflow.com/questions/66580186/is-there-any-maven-plugin-for-jaxb-3-0-jakarta-ee-9
единставенное что сработало, на офиц стр мавена и тд. не видел версию тупо зависимости idea, хотел jar тоже не вышло


java 17 использовал, в помнике использовал jakarta, web, web services, lombok, dev tools, для тестов зависимости,  

в ресурсах лежат credit.xsd изначальный по тз который давали
надо собрать maven clear/package

потом jaxb сделает java файлы
![img.png](img.png)
[CreditCheckRequest.class](target/classes/com/example/credit/CreditCheckRequest.class)
[CreditCheckResponse.class](target/classes/com/example/credit/CreditCheckResponse.class)
[ObjectFactory.class](target/classes/com/example/credit/ObjectFactory.class)
[package-info.class](target/classes/com/example/credit/package-info.class)

дальше если запустить проект перейти по ссылке http://localhost:8080/ws/creditCheck.wsdl сгенерируются creditCheck.wsdl 

я его сохранил в ресурсах/wsdl папке


логи
2025-09-10T23:46:22.250+05:00  INFO 27276 --- [ctor-http-nio-2] com.example.task.service.ScoreClient     : [ScoreClient] <-- decision=APPROVED score=720 reason=ok
2025-09-10T23:46:22.250+05:00  INFO 27276 --- [nio-8080-exec-7] c.example.task.ws.CreditCheckEndpoint    : [SOAP] CheckCredit result id=REQ-123 decision=APPROVED score=720
2025-09-10T23:46:22.251+05:00 DEBUG 27276 --- [nio-8080-exec-7] o.s.ws.server.MessageTracing.sent        : Sent response [SaajSoapMessage {http://example.com/credit}CreditCheckResponse] for request [SaajSoapMessage {http://example.com/credit}CreditCheckRequest]
![img.png](src/main/resources/img.png)
![img_1.png](src/main/resources/img_1.png)
![{6FE80302-C726-4928-B96A-832EA0EC3E64}.png](src/main/resources/%7B6FE80302-C726-4928-B96A-832EA0EC3E64%7D.png)
![{8FE7989E-8856-4E3D-A66C-5D7634D75B14}.png](src/main/resources/%7B8FE7989E-8856-4E3D-A66C-5D7634D75B14%7D.png)
![{A9343042-24E5-4632-8C11-CA3AF488156F}.png](src/main/resources/%7BA9343042-24E5-4632-8C11-CA3AF488156F%7D.png)

![img_1.png](img_1.png)


2025-09-10T23:48:41.001+05:00  INFO 27276 --- [ctor-http-nio-3] com.example.task.service.ScoreClient     : [ScoreClient] <-- decision=REJECTED score=720 reason=low score or amount too high
2025-09-10T23:48:41.001+05:00  INFO 27276 --- [nio-8080-exec-1] c.example.task.ws.CreditCheckEndpoint    : [SOAP] CheckCredit result id=REQ-123 decision=REJECTED score=720
2025-09-10T23:48:41.002+05:00 DEBUG 27276 --- [nio-8080-exec-1] o.s.ws.server.MessageTracing.sent        : Sent response [SaajSoapMessage {http://example.com/credit}CreditCheckResponse] for request [SaajSoapMessage {http://example.com/credit}CreditCheckRequest]





# test_task
