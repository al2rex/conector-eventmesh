package com.medisuply.eventconnector.route;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class KafkaToEventMeshRoute extends RouteBuilder {
    @Value("${eventmesh.url}")
    private String eventmeshUrl;

    @Value("${eventmesh.subject}")
    private String subject;

    @Override
    public void configure() throws Exception {
        from("kafka:{{kafka.topic}}?brokers={{kafka.bootstrap-servers}}&groupId=grupo2")
                .routeId("kafka-to-eventmesh")
                .log("📤 [Kafka→EventMesh] Mensaje recibido: ${body}")
                // El cuerpo del mensaje
                .setHeader("Content-Type", constant("application/json"))
                .setBody(simple("{\"content\":${body}}"))
                // Envío al EventMesh (endpoint legacy)
                .toD(eventmeshUrl + "/eventmesh/publish/" + subject)
                .log("✅ [Kafka→EventMesh] Enviado a EventMesh topic " + subject);
    }
}
