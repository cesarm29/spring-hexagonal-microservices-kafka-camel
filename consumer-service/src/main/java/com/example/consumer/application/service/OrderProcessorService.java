package com.example.consumer.application.service;

import com.example.consumer.domain.model.Order;
import com.example.consumer.domain.port.MessageConsumerPort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderProcessorService implements MessageConsumerPort {

    private final ObjectMapper objectMapper;

    @Override
    public void consumeOrder(String message) {
        try {
            Order order = objectMapper.readValue(message, Order.class);
            // Process the order, e.g., save to DB, send email, etc.
            System.out.println("Processing order: " + order);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
    }
}