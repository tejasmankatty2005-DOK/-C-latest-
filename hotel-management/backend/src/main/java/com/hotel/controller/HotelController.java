package com.hotel.controller;

import com.hotel.model.Booking;
import com.hotel.model.Guest;
import com.hotel.model.Room;
import com.hotel.service.HotelService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class HotelController {

    private static final HotelService service = new HotelService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   🏨  HOTEL MANAGEMENT SYSTEM  🏨    ║");
        System.out.println("╚══════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> showDashboard();
                case 2 -> roomsMenu();
                case 3 -> guestsMenu();
                case 4 -> bookingsMenu();
                case 0 -> { running = false; System.out.println("Goodbye! 👋"); }
                default -> System.out.println("❌ Invalid option.");
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n======= MAIN MENU =======");
        System.out.println("1. 📊 Dashboard");
        System.out.println("2. 🛏  Rooms");
        System.out.println("3. 👤 Guests");
        System.out.println("4. 📋 Bookings");
        System.out.println("0. 🚪 Exit");
    }

    // ─── DASHBOARD ───────────────────────────────────────────────────────

    private static void showDashboard() {
        try {
            System.out.println("\n===== 📊 DASHBOARD =====");
            System.out.printf("🛏  Total Rooms      : %d%n", service.getTotalRooms());
            System.out.printf("✅  Available Rooms  : %d%n", service.getAvailableRoomCount());
            System.out.printf("👤 Total Guests      : %d%n", service.getTotalGuests());
            System.out.printf("📋 Active Bookings   : %d%n", service.getActiveBookingCount());
            System.out.printf("💰 Total Revenue     : ₹%.2f%n", service.getTotalRevenue());
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // ─── ROOMS ───────────────────────────────────────────────────────────

    private static void roomsMenu() {
        System.out.println("\n--- Rooms Menu ---");
        System.out.println("1. View all rooms");
        System.out.println("2. View available rooms");
        System.out.println("3. Add new room");
        System.out.println("4. Update room status");
        int choice = readInt("Choice: ");
        try {
            switch (choice) {
                case 1 -> service.getAllRooms().forEach(System.out::println);
                case 2 -> service.getAvailableRooms().forEach(System.out::println);
                case 3 -> addRoom();
                case 4 -> updateRoomStatus();
            }
        } catch (SQLException e) {
            System.out.println("❌ DB Error: " + e.getMessage());
        }
    }

    private static void addRoom() throws SQLException {
        Room room = new Room();
        System.out.print("Room Number: "); room.setRoomNumber(scanner.nextLine().trim());
        System.out.print("Type (SINGLE/DOUBLE/SUITE/DELUXE): "); room.setRoomType(scanner.nextLine().trim().toUpperCase());
        room.setPricePerNight(readDouble("Price per night (₹): "));
        room.setFloor(readInt("Floor: "));
        System.out.print("Description: "); room.setDescription(scanner.nextLine().trim());
        System.out.println(service.addRoom(room) ? "✅ Room added!" : "❌ Failed.");
    }

    private static void updateRoomStatus() throws SQLException {
        int id = readInt("Room ID: ");
        System.out.print("New status (AVAILABLE/BOOKED/MAINTENANCE): ");
        String status = scanner.nextLine().trim().toUpperCase();
        System.out.println(service.updateRoomStatus(id, status) ? "✅ Updated!" : "❌ Failed.");
    }

    // ─── GUESTS ──────────────────────────────────────────────────────────

    private static void guestsMenu() {
        System.out.println("\n--- Guests Menu ---");
        System.out.println("1. View all guests");
        System.out.println("2. Register new guest");
        int choice = readInt("Choice: ");
        try {
            switch (choice) {
                case 1 -> service.getAllGuests().forEach(System.out::println);
                case 2 -> registerGuest();
            }
        } catch (SQLException e) {
            System.out.println("❌ DB Error: " + e.getMessage());
        }
    }

    private static void registerGuest() throws SQLException {
        Guest guest = new Guest();
        System.out.print("First Name: "); guest.setFirstName(scanner.nextLine().trim());
        System.out.print("Last Name: ");  guest.setLastName(scanner.nextLine().trim());
        System.out.print("Email: ");      guest.setEmail(scanner.nextLine().trim());
        System.out.print("Phone: ");      guest.setPhone(scanner.nextLine().trim());
        System.out.print("Address: ");    guest.setAddress(scanner.nextLine().trim());
        System.out.print("ID Proof: ");   guest.setIdProof(scanner.nextLine().trim());
        int id = service.registerGuest(guest);
        System.out.println(id > 0 ? "✅ Guest registered! ID: " + id : "❌ Failed.");
    }

    // ─── BOOKINGS ────────────────────────────────────────────────────────

    private static void bookingsMenu() {
        System.out.println("\n--- Bookings Menu ---");
        System.out.println("1. All bookings");
        System.out.println("2. Active bookings");
        System.out.println("3. Create new booking");
        System.out.println("4. Check-out");
        System.out.println("5. Cancel booking");
        int choice = readInt("Choice: ");
        try {
            switch (choice) {
                case 1 -> service.getAllBookings().forEach(System.out::println);
                case 2 -> service.getActiveBookings().forEach(System.out::println);
                case 3 -> createBooking();
                case 4 -> { int id = readInt("Booking ID: "); System.out.println(service.checkOut(id) ? "✅ Checked out!" : "❌ Failed."); }
                case 5 -> { int id = readInt("Booking ID: "); System.out.println(service.cancelBooking(id) ? "✅ Cancelled!" : "❌ Failed."); }
            }
        } catch (SQLException e) {
            System.out.println("❌ DB Error: " + e.getMessage());
        }
    }

    private static void createBooking() throws SQLException {
        service.getAllGuests().forEach(g -> System.out.printf("[%d] %s%n", g.getId(), g.getFullName()));
        int guestId = readInt("Guest ID: ");

        service.getAvailableRooms().forEach(System.out::println);
        int roomId = readInt("Room ID: ");

        System.out.print("Check-in (YYYY-MM-DD): ");
        LocalDate checkIn = LocalDate.parse(scanner.nextLine().trim());
        System.out.print("Check-out (YYYY-MM-DD): ");
        LocalDate checkOut = LocalDate.parse(scanner.nextLine().trim());
        System.out.print("Special requests (or leave blank): ");
        String special = scanner.nextLine().trim();

        Booking b = service.createBooking(guestId, roomId, checkIn, checkOut, special);
        System.out.println("✅ Booking created: " + b);
    }

    // ─── HELPERS ─────────────────────────────────────────────────────────

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) { scanner.next(); System.out.print(prompt); }
        int val = scanner.nextInt(); scanner.nextLine();
        return val;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) { scanner.next(); System.out.print(prompt); }
        double val = scanner.nextDouble(); scanner.nextLine();
        return val;
    }
}
