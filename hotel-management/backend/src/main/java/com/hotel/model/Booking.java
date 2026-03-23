package com.hotel.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Booking {
    private int id, guestId, roomId;
    private LocalDate checkInDate, checkOutDate;
    private double totalAmount, pricePerNight;
    private String status, specialRequests, guestName, roomNumber;

    public Booking() {}

    public Booking(int guestId, int roomId, LocalDate checkIn,
                   LocalDate checkOut, String specialRequests) {
        this.guestId = guestId; this.roomId = roomId;
        this.checkInDate = checkIn; this.checkOutDate = checkOut;
        this.specialRequests = specialRequests; this.status = "CONFIRMED";
    }

    public long getNights() {
        return (checkInDate != null && checkOutDate != null)
            ? ChronoUnit.DAYS.between(checkInDate, checkOutDate) : 0;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getGuestId() { return guestId; }
    public void setGuestId(int g) { this.guestId = g; }
    public int getRoomId() { return roomId; }
    public void setRoomId(int r) { this.roomId = r; }
    public LocalDate getCheckInDate() { return checkInDate; }
    public void setCheckInDate(LocalDate d) { this.checkInDate = d; }
    public LocalDate getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(LocalDate d) { this.checkOutDate = d; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double a) { this.totalAmount = a; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
    public String getSpecialRequests() { return specialRequests; }
    public void setSpecialRequests(String s) { this.specialRequests = s; }
    public String getGuestName() { return guestName; }
    public void setGuestName(String n) { this.guestName = n; }
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String r) { this.roomNumber = r; }
    public double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(double p) { this.pricePerNight = p; }

    @Override
    public String toString() {
        return String.format("Booking[#%d | %s | Room %s | %s to %s | Rs.%.2f | %s]",
                id, guestName, roomNumber, checkInDate, checkOutDate, totalAmount, status);
    }
}
