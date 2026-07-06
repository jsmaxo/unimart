package com.example.unimart.model;

public class Order {

    private String studentName;
    private String email;
    private String phone;
    private String bookTitle;
    private double price;

    public Order(String studentName, String email,
                 String phone, String bookTitle,
                 double price) {

        this.studentName = studentName;
        this.email = email;
        this.phone = phone;
        this.bookTitle = bookTitle;
        this.price = price;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public double getPrice() {
        return price;
    }
}