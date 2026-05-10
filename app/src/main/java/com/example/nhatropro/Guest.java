package com.example.nhatropro;

public class Guest {
    private String name, room, cccd, phone, dateIn, status;

    public Guest(String name, String room, String cccd, String phone, String dateIn, String status) {
        this.name = name;
        this.room = room;
        this.cccd = cccd;
        this.phone = phone;
        this.dateIn = dateIn;
        this.status = status;
    }

    public String getName() { return name; }
    public String getRoom() { return room; }
    public String getPhone() { return phone; }
    public String getStatus() { return status; }
}