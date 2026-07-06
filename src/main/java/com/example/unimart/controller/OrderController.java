package com.example.unimart.controller;

import com.example.unimart.discount.FirstYearDiscount;
import com.example.unimart.model.Order;
import com.example.unimart.notification.EmailNotification;
import com.example.unimart.notification.OrderPublisher;
import com.example.unimart.notification.SMSNotification;
import com.example.unimart.payment.PaymentStrategy;
import com.example.unimart.paymentfactory.PaymentFactory;
import com.example.unimart.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @GetMapping("/order")
    public String order(){

        Order order = new Order(
                "Janith",
                "abc@gmail.com",
                "0711111111",
                "Design Patterns",
                5000
        );

        PaymentStrategy payment =
                PaymentFactory.getPayment("PAYPAL");

        OrderPublisher publisher = new OrderPublisher();

        publisher.subscribe(new EmailNotification());
        publisher.subscribe(new SMSNotification());

        OrderService service = new OrderService();

        service.process(order,
                payment,
                new FirstYearDiscount(),
                publisher);

        return "Order Processed";
    }
}