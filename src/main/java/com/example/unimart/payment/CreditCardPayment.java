package com.example.unimart.payment;

public class CreditCardPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {

        System.out.println("Credit Card Payment : " + amount);

    }
}