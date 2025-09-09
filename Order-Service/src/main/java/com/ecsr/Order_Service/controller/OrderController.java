package com.ecsr.Order_Service.controller;

import com.ecsr.Order_Service.producer.OrderProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping("/{orderId}")
    public ResponseEntity<String> sendOrders(@PathVariable String orderId){
        orderProducer.sendOrder(orderId);
        return ResponseEntity.ok("Order created successfully!!"+orderId);
    }

}
