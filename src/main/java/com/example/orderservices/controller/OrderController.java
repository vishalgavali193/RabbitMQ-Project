package com.example.orderservices.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.orderservices.model.Order;
import com.example.orderservices.service.OrderProducer;
import com.example.orderservices.client.PaymentClient;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderProducer producer;

    @Autowired
    private PaymentClient paymentClient;

    @PostMapping
    public String createOrder(@RequestBody Order order) {

        // Send to RabbitMQ
        producer.sendOrder(order);

        String paymentResponse;

        try {
            // Try calling Payment Service
            paymentResponse = paymentClient.processPayment(order);
        } catch (Exception e) {
            // If Payment Service is down
            paymentResponse = "Payment Service Not Available";
        }

        return "Order Sent Successfully | " + paymentResponse;
    }
}