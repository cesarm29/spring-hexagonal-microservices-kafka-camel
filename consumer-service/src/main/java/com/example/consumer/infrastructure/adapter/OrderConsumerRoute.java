package com.example.consumer.infrastructure.adapter;

import com.example.consumer.application.service.OrderProcessorService;
import lombok.RequiredArgsConstructor;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderConsumerRoute extends RouteBuilder {

    private final OrderProcessorService orderProcessorService;

    @Override
    public void configure() {
        from("kafka:orders")
                .process(exchange -> {
                    String message = exchange.getIn().getBody(String.class);
                    orderProcessorService.consumeOrder(message);
                });
    }
}