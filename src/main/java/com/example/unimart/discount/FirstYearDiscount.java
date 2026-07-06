package com.example.unimart.discount;

public class FirstYearDiscount implements DiscountStrategy {

    @Override
    public double calculate(double price) {

        return price * 0.90;

    }
}