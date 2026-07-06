package com.example.unimart.payment;

public class BankTransferPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {

        System.out.println("Bank Transfer Payment : " + amount);

    }
}