package com.example.atelierrest.kafka;

import com.example.atelierrest.events.LogementEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class LogementEventProducer {
    private final KafkaTemplate<String, LogementEvent> kafkaTemplate;
    private static final String TOPIC = "logement-events";
    public void send(LogementEvent event) {
        System.out.println("➡️ Envoi event vers Kafka : " + event);
        kafkaTemplate.send(TOPIC, String.valueOf(event.getReference()), event);
    }
}