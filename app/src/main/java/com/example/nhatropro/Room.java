package com.example.nhatropro;

public class Room {
    private String name, status, detail, price;
    public Room(String name, String status, String detail, String price) {
        this.name = name; this.status = status; this.detail = detail; this.price = price;
    }
    public String getName() { return name; }
    public String getStatus() { return status; }
    public String getDetail() { return detail; }
    public String getPrice() { return price; }
}