package com.example.producer.application.service;

import com.example.producer.domain.model.Order;
import com.example.producer.domain.port.MessagePublisherPort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final MessagePublisherPort messagePublisherPort;
    private final ObjectMapper objectMapper;

    public void createOrder(Order order) throws JsonProcessingException {
        String message = objectMapper.writeValueAsString(order);
        messagePublisherPort.publishOrder("orders", message);
    }
}