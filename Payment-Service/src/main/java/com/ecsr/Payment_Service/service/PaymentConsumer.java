package com.ecsr.Payment_Service.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymentConsumer {

    private RabbitTemplate rabbitTemplate;

    public PaymentConsumer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.order.shipped}")
    private String orderShippedKey;

    public void consume(String message){
        System.out.println("Payment Service received: " + message);
        System.out.println("Processing payment...");

        //After payment - order shipped
        String shippedMessage="Shipping triggered for "+message;
        rabbitTemplate.convertAndSend(exchange,orderShippedKey,shippedMessage);
        System.out.println("Payment service sent: "+shippedMessage);
    }
}
