package com.example.consumer.domain.port;

public interface MessageConsumerPort {
    void consumeOrder(String message);
}