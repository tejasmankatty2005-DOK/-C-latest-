package com.hotel.model;

public class Room {
    private int id;
    private String roomNumber;
    private String roomType;
    private double pricePerNight;
    private String status;
    private int floor;
    private String description;

    public Room() {}

    public Room(int id, String roomNumber, String roomType, double pricePerNight,
                String status, int floor, String description) {
        this.id = id; this.roomNumber = roomNumber; this.roomType = roomType;
        this.pricePerNight = pricePerNight; this.status = status;
        this.floor = floor; this.description = description;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String r) { this.roomNumber = r; }
    public String getRoomType() { return roomType; }
    public void setRoomType(String t) { this.roomType = t; }
    public double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(double p) { this.pricePerNight = p; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
    public int getFloor() { return floor; }
    public void setFloor(int f) { this.floor = f; }
    public String getDescription() { return description; }
    public void setDescription(String d) { this.description = d; }

    @Override
    public String toString() {
        return String.format("Room[%s | %s | Rs.%.2f/night | %s | Floor %d]",
                roomNumber, roomType, pricePerNight, status, floor);
    }
}
