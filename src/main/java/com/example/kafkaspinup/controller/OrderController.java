package com.example.kafkaspinup.controller;

import com.example.kafkaspinup.kafka.OrderProducer;
import com.example.kafkaspinup.model.Order;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer producer;

    public OrderController(OrderProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public String createOrder(@RequestBody Order order) {
        producer.send(order);
        return "✅ Order sent to Kafka";
    }
}
