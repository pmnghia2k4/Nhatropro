package com.example.nhatropro; // Thay package của bạn

public class Contract {
    private String id, tenant, room, startDate, endDate, rentAmount, depositAmount, status;

    public Contract(String id, String tenant, String room, String startDate, String endDate, String rentAmount, String depositAmount, String status) {
        this.id = id;
        this.tenant = tenant;
        this.room = room;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rentAmount = rentAmount;
        this.depositAmount = depositAmount;
        this.status = status;
    }

    public String getId() { return id; }
    public String getTenant() { return tenant; }
    public String getRoom() { return room; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public String getRentAmount() { return rentAmount; }
    public String getDepositAmount() { return depositAmount; }
    public String getStatus() { return status; }
}