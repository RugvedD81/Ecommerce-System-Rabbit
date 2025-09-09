package com.ecsr.Shipping_Service.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    @RabbitListener(queues = {"${rabbitmq.queue.shipping}"})
    public void consume(String message){
        System.out.println("Shipping service received: "+message);
        System.out.println("Shipping order....");
    }
}
