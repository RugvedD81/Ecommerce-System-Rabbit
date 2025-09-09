package com.ecsr.Inventory_Service.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class InventoryConsumer {

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.order.paid}")
    private String orderPaidKey;

    private RabbitTemplate rabbitTemplate;

    public InventoryConsumer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void consume(String message){
        System.out.println("Inventory service received: "+message);
        System.out.println("Updating stock...");


        //After stock update - publish order paid
        String paidMessage="Payment triggered for "+message;
        rabbitTemplate.convertAndSend(exchange,orderPaidKey,paidMessage);
        System.out.println("Inventory service sent: "+paidMessage);
    }


}

