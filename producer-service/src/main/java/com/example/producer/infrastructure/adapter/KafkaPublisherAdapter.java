package com.example.producer.infrastructure.adapter;

import com.example.producer.domain.port.MessagePublisherPort;
import lombok.RequiredArgsConstructor;
import org.apache.camel.ProducerTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class KafkaPublisherAdapter implements MessagePublisherPort {

    private final ProducerTemplate producerTemplate;

    @Override
    public void publishOrder(String topic, String message) {
        producerTemplate.sendBody("kafka:" + topic, message);
    }
}