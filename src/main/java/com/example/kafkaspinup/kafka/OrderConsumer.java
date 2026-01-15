package com.example.kafkaspinup.kafka;

import com.example.kafkaspinup.model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {

    @KafkaListener(topics = "orders", groupId = "order-group")
    public void consume(Order order) {
        System.out.println(
                "📦 Received order: " +
                        order.getQuantity() + " x " +
                        order.getItem() +
                        " from " + order.getUser()
        );
    }
}
