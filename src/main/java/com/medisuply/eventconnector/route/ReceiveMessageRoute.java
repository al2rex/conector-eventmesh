package com.medisuply.eventconnector.route;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ReceiveMessageRoute extends RouteBuilder {
    @Value("${pulsar.topic}")
    private String pulsarTopic;

    @Value("${pulsar.service-url}")
    private String pulsarServiceUrl;

    @Override
    public void configure() throws Exception {

        // Configuración REST (usa servlet embebido)
        restConfiguration()
                .component("servlet")
                .bindingMode(org.apache.camel.model.rest.RestBindingMode.off);

        // Define el endpoint REST y su ruta
        rest("/receiveMessage")
                .post()
                .to("direct:handleEventMeshMessage");

        // Ruta interna que procesa lo recibido
        from("direct:handleEventMeshMessage")
                .routeId("receive-message-route")
                .log("📬 [EventMesh→Camel] Mensaje recibido: ${body}")
                .toD("pulsar:persistent://public/default/" + pulsarTopic + "?serviceUrl=" + pulsarServiceUrl)
                .log("✅ [Camel→Pulsar] Mensaje publicado en Pulsar topic {{pulsar.topic}}");
    }
}
