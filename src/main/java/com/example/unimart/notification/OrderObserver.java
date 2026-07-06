package com.example.unimart.notification;

import com.example.unimart.model.Order;

public interface OrderObserver {

    void update(Order order);

}