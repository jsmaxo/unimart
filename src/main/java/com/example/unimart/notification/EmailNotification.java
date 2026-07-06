package com.example.unimart.notification;

import com.example.unimart.model.Order;

public class EmailNotification implements OrderObserver{

    @Override
    public void update(Order order){

        System.out.println("Email sent to "
                + order.getEmail());

    }

}