package com.emm.msparticipants.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EventProducer {

    public static final String TOPIC = "participantes-eventos";

    private final KafkaTemplate<String, String> kafkaTemplate;

    public EventProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publicar(String mensaje) {
        kafkaTemplate.send(TOPIC, mensaje);
    }
}