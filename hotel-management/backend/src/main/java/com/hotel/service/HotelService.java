package com.hotel.service;

import com.hotel.dao.BookingDAO;
import com.hotel.dao.GuestDAO;
import com.hotel.dao.RoomDAO;
import com.hotel.model.Booking;
import com.hotel.model.Guest;
import com.hotel.model.Room;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class HotelService {

    private final RoomDAO roomDAO = new RoomDAO();
    private final GuestDAO guestDAO = new GuestDAO();
    private final BookingDAO bookingDAO = new BookingDAO();

    // ─── ROOM OPERATIONS ─────────────────────────────────────────────────

    public List<Room> getAllRooms() throws SQLException {
        return roomDAO.getAllRooms();
    }

    public List<Room> getAvailableRooms() throws SQLException {
        return roomDAO.getAvailableRooms();
    }

    public boolean addRoom(Room room) throws SQLException {
        if (room.getRoomNumber() == null || room.getRoomNumber().isBlank())
            throw new IllegalArgumentException("Room number cannot be empty.");
        if (room.getPricePerNight() <= 0)
            throw new IllegalArgumentException("Price must be greater than zero.");
        room.setStatus("AVAILABLE");
        return roomDAO.addRoom(room);
    }

    public boolean updateRoomStatus(int roomId, String status) throws SQLException {
        return roomDAO.updateRoomStatus(roomId, status);
    }

    // ─── GUEST OPERATIONS ────────────────────────────────────────────────

    public List<Guest> getAllGuests() throws SQLException {
        return guestDAO.getAllGuests();
    }

    public int registerGuest(Guest guest) throws SQLException {
        if (guest.getEmail() == null || guest.getEmail().isBlank())
            throw new IllegalArgumentException("Guest email is required.");
        if (guestDAO.getGuestByEmail(guest.getEmail()) != null)
            throw new IllegalArgumentException("A guest with this email already exists.");
        return guestDAO.addGuest(guest);
    }

    public boolean updateGuest(Guest guest) throws SQLException {
        return guestDAO.updateGuest(guest);
    }

    // ─── BOOKING OPERATIONS ──────────────────────────────────────────────

    public List<Booking> getAllBookings() throws SQLException {
        return bookingDAO.getAllBookings();
    }

    public List<Booking> getActiveBookings() throws SQLException {
        return bookingDAO.getActiveBookings();
    }

    public Booking createBooking(int guestId, int roomId,
                                  LocalDate checkIn, LocalDate checkOut,
                                  String specialRequests) throws SQLException {

        // Validations
        if (checkIn == null || checkOut == null)
            throw new IllegalArgumentException("Check-in and check-out dates are required.");
        if (!checkOut.isAfter(checkIn))
            throw new IllegalArgumentException("Check-out must be after check-in.");
        if (checkIn.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Check-in cannot be in the past.");

        Room room = roomDAO.getRoomById(roomId);
        if (room == null) throw new IllegalArgumentException("Room not found.");
        if (!"AVAILABLE".equals(room.getStatus()))
            throw new IllegalStateException("Room " + room.getRoomNumber() + " is not available.");

        Guest guest = guestDAO.getGuestById(guestId);
        if (guest == null) throw new IllegalArgumentException("Guest not found.");

        long nights = checkIn.until(checkOut).getDays();
        double total = nights * room.getPricePerNight();

        Booking booking = new Booking(guestId, roomId, checkIn, checkOut, specialRequests);
        booking.setTotalAmount(total);

        int id = bookingDAO.createBooking(booking);
        booking.setId(id);
        booking.setGuestName(guest.getFullName());
        booking.setRoomNumber(room.getRoomNumber());

        return booking;
    }

    public boolean checkOut(int bookingId) throws SQLException {
        return bookingDAO.checkOut(bookingId);
    }

    public boolean cancelBooking(int bookingId) throws SQLException {
        return bookingDAO.cancelBooking(bookingId);
    }

    // ─── DASHBOARD STATS ─────────────────────────────────────────────────

    public int getTotalRooms() throws SQLException { return roomDAO.getTotalRooms(); }
    public int getAvailableRoomCount() throws SQLException { return roomDAO.getAvailableRoomCount(); }
    public int getTotalGuests() throws SQLException { return guestDAO.getTotalGuests(); }
    public int getActiveBookingCount() throws SQLException { return bookingDAO.getActiveBookingCount(); }
    public double getTotalRevenue() throws SQLException { return bookingDAO.getTotalRevenue(); }
}
