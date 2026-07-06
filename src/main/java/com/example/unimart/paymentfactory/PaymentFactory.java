package com.example.unimart.paymentfactory;

import com.example.unimart.payment.*;

public class PaymentFactory {

    public static PaymentStrategy getPayment(String type){

        switch(type){

            case "CARD":
                return new CreditCardPayment();

            case "PAYPAL":
                return new PayPalPayment();

            case "BANK":
                return new BankTransferPayment();

            default:
                throw new IllegalArgumentException("Invalid Payment");
        }

    }

}