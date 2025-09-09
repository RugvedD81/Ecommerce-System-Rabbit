package com.ecsr.Order_Service.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.order.created}")
    private String orderCreatedKey;

    private static final Logger logger= LoggerFactory.getLogger(OrderProducer.class);

    private RabbitTemplate rabbitTemplate;

    public OrderProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendOrder(String orderId){
        String message="Order created with ID: "+orderId;
        rabbitTemplate.convertAndSend(exchange,orderCreatedKey,message);
        logger.info("Sent -> "+message);

    }
}
