package com.example.kafkaspinup.kafka;

import com.example.kafkaspinup.model.Order;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderProducer {

    private final KafkaTemplate<String, Order> kafkaTemplate;

    public OrderProducer(KafkaTemplate<String, Order> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    private static final String TOPIC = "orders";

    public void send(Order order) {

        // ✅ Generate ID here (producer responsibility)
        order.setOrderId(UUID.randomUUID().toString());

        kafkaTemplate.send("orders", order);

        System.out.println("✅ Sent order to Kafka: " + order.getOrderId());
    }
}