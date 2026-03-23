package com.hotel.dao;

import com.hotel.model.Booking;
import com.hotel.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public List<Booking> getAllBookings() throws SQLException {
        List<Booking> bookings = new ArrayList<>();
        String sql = """
            SELECT b.*, 
                   CONCAT(g.first_name, ' ', g.last_name) AS guest_name,
                   r.room_number, r.price_per_night
            FROM bookings b
            JOIN guests g ON b.guest_id = g.id
            JOIN rooms r ON b.room_id = r.id
            ORDER BY b.created_at DESC
            """;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                bookings.add(mapRow(rs));
            }
        }
        return bookings;
    }

    public List<Booking> getActiveBookings() throws SQLException {
        List<Booking> bookings = new ArrayList<>();
        String sql = """
            SELECT b.*, 
                   CONCAT(g.first_name, ' ', g.last_name) AS guest_name,
                   r.room_number, r.price_per_night
            FROM bookings b
            JOIN guests g ON b.guest_id = g.id
            JOIN rooms r ON b.room_id = r.id
            WHERE b.status IN ('CONFIRMED', 'CHECKED_IN')
            ORDER BY b.check_in_date
            """;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                bookings.add(mapRow(rs));
            }
        }
        return bookings;
    }

    public int createBooking(Booking booking) throws SQLException {
        String sql = """
            INSERT INTO bookings (guest_id, room_id, check_in_date, check_out_date, 
            total_amount, status, special_requests) VALUES (?,?,?,?,?,?,?)
            """;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, booking.getGuestId());
            ps.setInt(2, booking.getRoomId());
            ps.setDate(3, Date.valueOf(booking.getCheckInDate()));
            ps.setDate(4, Date.valueOf(booking.getCheckOutDate()));
            ps.setDouble(5, booking.getTotalAmount());
            ps.setString(6, booking.getStatus());
            ps.setString(7, booking.getSpecialRequests());
            ps.executeUpdate();

            // Update room status to BOOKED
            updateRoomStatus(conn, booking.getRoomId(), "BOOKED");

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    public boolean checkOut(int bookingId) throws SQLException {
        String sql = "UPDATE bookings SET status = 'CHECKED_OUT' WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            boolean updated = ps.executeUpdate() > 0;

            if (updated) {
                // Free up the room
                int roomId = getRoomIdByBooking(conn, bookingId);
                if (roomId > 0) updateRoomStatus(conn, roomId, "AVAILABLE");
            }
            return updated;
        }
    }

    public boolean cancelBooking(int bookingId) throws SQLException {
        String sql = "UPDATE bookings SET status = 'CANCELLED' WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            boolean updated = ps.executeUpdate() > 0;

            if (updated) {
                int roomId = getRoomIdByBooking(conn, bookingId);
                if (roomId > 0) updateRoomStatus(conn, roomId, "AVAILABLE");
            }
            return updated;
        }
    }

    public int getActiveBookingCount() throws SQLException {
        String sql = "SELECT COUNT(*) FROM bookings WHERE status IN ('CONFIRMED','CHECKED_IN')";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    public double getTotalRevenue() throws SQLException {
        String sql = "SELECT IFNULL(SUM(total_amount),0) FROM bookings WHERE status = 'CHECKED_OUT'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getDouble(1);
        }
        return 0;
    }

    private void updateRoomStatus(Connection conn, int roomId, String status) throws SQLException {
        String sql = "UPDATE rooms SET status = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, roomId);
            ps.executeUpdate();
        }
    }

    private int getRoomIdByBooking(Connection conn, int bookingId) throws SQLException {
        String sql = "SELECT room_id FROM bookings WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("room_id");
            }
        }
        return -1;
    }

    private Booking mapRow(ResultSet rs) throws SQLException {
        Booking b = new Booking();
        b.setId(rs.getInt("id"));
        b.setGuestId(rs.getInt("guest_id"));
        b.setRoomId(rs.getInt("room_id"));
        b.setCheckInDate(rs.getDate("check_in_date").toLocalDate());
        b.setCheckOutDate(rs.getDate("check_out_date").toLocalDate());
        b.setTotalAmount(rs.getDouble("total_amount"));
        b.setStatus(rs.getString("status"));
        b.setSpecialRequests(rs.getString("special_requests"));
        b.setGuestName(rs.getString("guest_name"));
        b.setRoomNumber(rs.getString("room_number"));
        b.setPricePerNight(rs.getDouble("price_per_night"));
        return b;
    }
}
