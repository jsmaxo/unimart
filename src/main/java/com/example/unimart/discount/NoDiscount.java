package com.example.unimart.discount;

public class NoDiscount implements DiscountStrategy {

    @Override
    public double calculate(double price) {

        return price;

    }
}