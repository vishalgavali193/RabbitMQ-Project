package com.example.orderservices.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.example.orderservices.config.RabbitMQConfig;
import com.example.orderservices.model.Order;

@Service
public class OrderConsumer {

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receiveOrder(Order order) {
        System.out.println("Order Received: " + order.getProduct());
    }
}