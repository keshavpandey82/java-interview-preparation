package com.example.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    @KafkaListener(topics = "orders", groupId = "spring-order-group")
    public void consume(String message) {
        System.out.println("Received message: " + message);
    }
}
