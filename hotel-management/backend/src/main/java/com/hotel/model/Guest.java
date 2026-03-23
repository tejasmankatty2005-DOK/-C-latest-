package com.hotel.model;

public class Guest {
    private int id;
    private String firstName, lastName, email, phone, address, idProof;

    public Guest() {}

    public Guest(int id, String firstName, String lastName,
                 String email, String phone, String address, String idProof) {
        this.id = id; this.firstName = firstName; this.lastName = lastName;
        this.email = email; this.phone = phone;
        this.address = address; this.idProof = idProof;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String n) { this.firstName = n; }
    public String getLastName() { return lastName; }
    public void setLastName(String n) { this.lastName = n; }
    public String getFullName() { return firstName + " " + lastName; }
    public String getEmail() { return email; }
    public void setEmail(String e) { this.email = e; }
    public String getPhone() { return phone; }
    public void setPhone(String p) { this.phone = p; }
    public String getAddress() { return address; }
    public void setAddress(String a) { this.address = a; }
    public String getIdProof() { return idProof; }
    public void setIdProof(String i) { this.idProof = i; }

    @Override
    public String toString() {
        return String.format("Guest[%s | %s | %s]", getFullName(), email, phone);
    }
}
