package com.example.hotel;

public class Room {
    public final int number;
    public final String category;
    public final int pricePerNight;
    public final String status;
    public final String guestName;
    public final String phone;
    public final String dates;
    public final int nights;
    public final String note;

    public Room(int number, String category, int pricePerNight, String status,
                String guestName, String phone, String dates, int nights, String note) {
        this.number = number;
        this.category = category;
        this.pricePerNight = pricePerNight;
        this.status = status;
        this.guestName = guestName == null ? "" : guestName;
        this.phone = phone == null ? "" : phone;
        this.dates = dates == null ? "" : dates;
        this.nights = Math.max(0, nights);
        this.note = note == null ? "" : note;
    }

    public int totalPrice() {
        return HotelLogic.calculateTotalPrice(pricePerNight, nights);
    }
}
