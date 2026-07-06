package com.example.unimart.payment;

public class PayPalPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {

        System.out.println("PayPal Payment : " + amount);

    }
}