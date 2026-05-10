package com.example.nhatropro; // Sửa tên Package

public class InvoiceData {
    private String room, name, total, status;

    public InvoiceData(String room, String name, String total, String status) {
        this.room = room; this.name = name; this.total = total; this.status = status;
    }
    public String getRoom() { return room; }
    public String getName() { return name; }
    public String getTotal() { return total; }
    public String getStatus() { return status; }
}