package org.example.orders.controller;

import lombok.AllArgsConstructor;
import org.example.orders.entity.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

@AllArgsConstructor
@RestController
@RequestMapping("/orders")
public class OrderController {

    private final ObjectMapper objectMapper;
    private KafkaTemplate<Long, String> kafkaTemplate;

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody Order order) {
        String message = objectMapper.writeValueAsString(order);
        kafkaTemplate.send("new_orders", message);
        return ResponseEntity.ok("Order created");

    }
}
