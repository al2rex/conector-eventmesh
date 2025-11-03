//package com.medisuply.eventconnector.route;
//
//import org.apache.camel.builder.RouteBuilder;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//@Component
//public class EventMeshToPulsarRoute  extends RouteBuilder {
//    @Value("${eventmesh.url}")
//    private String eventmeshUrl;
//
//    @Value("${eventmesh.url.suscriptionlocal}")
//    private String eventmeshUrlSuscriptionLocal;
//
//    @Value("${eventmesh.topic}")
//    private String eventmeshTopic;
//
//    @Value("${pulsar.topic}")
//    private String pulsarTopic;
//
//    @Value("${pulsar.service-url}")
//    private String pulsarServiceUrl;
//
//    @Value("${server.port:8080}")
//    private int serverPort;
//
//    @Override
//    public void configure() throws Exception {
//
//        from("timer://eventmesh-poll?period=10s")
//                .routeId("eventmesh-to-pulsar")
//
//                .setBody(simple("{"
//                        + "\"url\":\"http://camel-connector-svc.eventmesh-connectors.svc.cluster.local:8080/receiveMessage\","
//                        + "\"consumerGroup\":\"camel-group\","
//                        + "\"topic\":\"" + eventmeshTopic + "\","
//                        + "\"mode\":\"CLUSTER\","
//                        + "\"idc\":\"idc1\","
//                        + "\"env\":\"PRD\","
//                        + "\"sys\":\"camel\","
//                        + "\"app\":\"eventbridge\","
//                        + "\"consumerId\":\"camel-consumer\""
//                        + "}"))
//
//                // Header obligatorio
//                .setHeader("Content-Type", constant("application/json; charset=UTF-8"))
//
//                // Llamada a EventMesh
//                .toD(eventmeshUrlSuscriptionLocal)
//                .log("📥 [EventMesh→Pulsar] HTTP Status: ${header.CamelHttpResponseCode}, Body: ${body}")
//
//                // Enviar a Pulsar
//                .toD("pulsar:persistent://public/default/" + pulsarTopic + "?serviceUrl=" + pulsarServiceUrl)
//                .log("✅ [EventMesh→Pulsar] Mensaje enviado a Pulsar topic " + pulsarTopic);
//    }
//
//}
