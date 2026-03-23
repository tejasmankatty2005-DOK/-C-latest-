-- Hotel Management System Database Schema
CREATE DATABASE IF NOT EXISTS hotel_management;
USE hotel_management;

-- Rooms Table
CREATE TABLE IF NOT EXISTS rooms (
    id INT AUTO_INCREMENT PRIMARY KEY,
    room_number VARCHAR(10) NOT NULL UNIQUE,
    room_type ENUM('SINGLE', 'DOUBLE', 'SUITE', 'DELUXE') NOT NULL,
    price_per_night DECIMAL(10,2) NOT NULL,
    status ENUM('AVAILABLE', 'BOOKED', 'MAINTENANCE') DEFAULT 'AVAILABLE',
    floor INT NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Guests Table
CREATE TABLE IF NOT EXISTS guests (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    address TEXT,
    id_proof VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Bookings Table
CREATE TABLE IF NOT EXISTS bookings (
    id INT AUTO_INCREMENT PRIMARY KEY,
    guest_id INT NOT NULL,
    room_id INT NOT NULL,
    check_in_date DATE NOT NULL,
    check_out_date DATE NOT NULL,
    total_amount DECIMAL(10,2),
    status ENUM('CONFIRMED', 'CHECKED_IN', 'CHECKED_OUT', 'CANCELLED') DEFAULT 'CONFIRMED',
    special_requests TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (guest_id) REFERENCES guests(id) ON DELETE CASCADE,
    FOREIGN KEY (room_id) REFERENCES rooms(id) ON DELETE CASCADE
);

-- Staff Table
CREATE TABLE IF NOT EXISTS staff (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    role ENUM('MANAGER', 'RECEPTIONIST', 'HOUSEKEEPING', 'MAINTENANCE') NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    shift ENUM('MORNING', 'AFTERNOON', 'NIGHT') NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Sample Data
INSERT INTO rooms (room_number, room_type, price_per_night, floor, description) VALUES
('101', 'SINGLE', 2500.00, 1, 'Cozy single room with garden view'),
('102', 'DOUBLE', 4500.00, 1, 'Spacious double room with city view'),
('201', 'SUITE', 9000.00, 2, 'Luxury suite with separate living area'),
('202', 'DELUXE', 6500.00, 2, 'Deluxe room with sea view'),
('301', 'SINGLE', 2500.00, 3, 'Single room with mountain view'),
('302', 'DOUBLE', 4500.00, 3, 'Double room with balcony');

INSERT INTO guests (first_name, last_name, email, phone, address) VALUES
('Arjun', 'Sharma', 'arjun.sharma@email.com', '+91-9876543210', 'Mumbai, Maharashtra'),
('Priya', 'Patel', 'priya.patel@email.com', '+91-9876543211', 'Pune, Maharashtra'),
('Rahul', 'Verma', 'rahul.verma@email.com', '+91-9876543212', 'Delhi, India');

INSERT INTO staff (name, role, email, phone, shift) VALUES
('Vikram Singh', 'MANAGER', 'vikram@hotel.com', '+91-9000000001', 'MORNING'),
('Neha Gupta', 'RECEPTIONIST', 'neha@hotel.com', '+91-9000000002', 'MORNING'),
('Suresh Kumar', 'HOUSEKEEPING', 'suresh@hotel.com', '+91-9000000003', 'AFTERNOON');
