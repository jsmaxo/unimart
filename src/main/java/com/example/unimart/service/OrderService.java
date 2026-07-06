package com.example.unimart.service;

import com.example.unimart.discount.DiscountStrategy;
import com.example.unimart.model.Order;
import com.example.unimart.notification.OrderPublisher;
import com.example.unimart.payment.PaymentStrategy;

public class OrderService {

    public void process(Order order,
                        PaymentStrategy payment,
                        DiscountStrategy discount,
                        OrderPublisher publisher){

        double finalPrice =
                discount.calculate(order.getPrice());

        payment.pay(finalPrice);

        publisher.notifyObservers(order);

        System.out.println("Receipt Generated");

    }

}