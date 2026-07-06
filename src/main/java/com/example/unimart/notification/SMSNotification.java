package com.example.unimart.notification;

import com.example.unimart.model.Order;

public class SMSNotification implements OrderObserver{

    @Override
    public void update(Order order){

        System.out.println("SMS sent to "
                + order.getPhone());

    }

}