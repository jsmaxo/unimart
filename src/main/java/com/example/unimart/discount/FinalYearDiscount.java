package com.example.unimart.discount;

public class FinalYearDiscount implements DiscountStrategy {

    @Override
    public double calculate(double price) {

        return price * 0.80;

    }
}