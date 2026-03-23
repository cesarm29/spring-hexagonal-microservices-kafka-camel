package com.example.producer.domain.port;

public interface MessagePublisherPort {
    void publishOrder(String topic, String message);
}