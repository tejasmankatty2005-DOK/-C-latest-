# 🏨 Hotel Management System

A full-stack Hotel Management System built with **Java + MySQL** (backend) and **HTML/CSS/JS** (frontend).

---

## 📁 Project Structure

```
hotel-management/
├── backend/
│   ├── pom.xml
│   └── src/main/java/com/hotel/
│       ├── model/
│       │   ├── Room.java
│       │   ├── Guest.java
│       │   └── Booking.java
│       ├── dao/
│       │   ├── RoomDAO.java
│       │   ├── GuestDAO.java
│       │   └── BookingDAO.java
│       ├── service/
│       │   └── HotelService.java
│       ├── controller/
│       │   └── HotelController.java       ← CLI entry point
│       └── util/
│           └── DBConnection.java
│   └── src/main/resources/
│       └── schema.sql                     ← Database setup
│
└── frontend/
    ├── index.html                         ← Dashboard
    ├── css/style.css
    ├── js/main.js
    └── pages/
        ├── rooms.html
        ├── guests.html
        └── bookings.html
```

---

## ⚙️ Prerequisites

| Tool | Version |
|------|---------|
| Java JDK | 17+ |
| Maven | 3.8+ |
| MySQL | 8.0+ |
| Any browser | For frontend |

---

## 🚀 Setup Guide

### Step 1 — MySQL Database

```sql
-- Open MySQL and run:
SOURCE backend/src/main/resources/schema.sql;
```

Or manually:
```bash
mysql -u root -p < backend/src/main/resources/schema.sql
```

### Step 2 — Configure DB Credentials

Edit `backend/src/main/java/com/hotel/util/DBConnection.java`:

```java
private static final String URL      = "jdbc:mysql://localhost:3306/hotel_management";
private static final String USER     = "root";
private static final String PASSWORD = "your_password";  // ← Change this
```

### Step 3 — Build & Run Backend (CLI)

```bash
cd backend
mvn clean package -q
java -jar target/hotel-management-jar-with-dependencies.jar
```

You'll see the interactive CLI menu:

```
╔══════════════════════════════════════╗
║   🏨  HOTEL MANAGEMENT SYSTEM  🏨    ║
╚══════════════════════════════════════╝

======= MAIN MENU =======
1. 📊 Dashboard
2. 🛏  Rooms
3. 👤 Guests
4. 📋 Bookings
0. 🚪 Exit
```

### Step 4 — Open Frontend

Simply open in your browser:
```
frontend/index.html
```
> No server required — it's pure HTML/CSS/JS.

---

## 🗄️ Database Schema

### Tables

| Table | Description |
|-------|-------------|
| `rooms` | Room inventory with type, price, status |
| `guests` | Guest profiles |
| `bookings` | Booking records linking guests ↔ rooms |
| `staff` | Staff roster |

### Room Status Flow
```
AVAILABLE → BOOKED → AVAILABLE
              ↓
          MAINTENANCE → AVAILABLE
```

### Booking Status Flow
```
CONFIRMED → CHECKED_IN → CHECKED_OUT
     ↓
 CANCELLED
```

---

## 🧱 Architecture

```
Frontend (HTML/CSS/JS)
        ↕  HTTP/REST (future)
HotelController  ← CLI (current)
        ↕
HotelService     ← Business Logic + Validation
        ↕
DAO Layer        ← SQL via JDBC
        ↕
MySQL Database
```

---

## ✨ Features

- **Rooms**: Add, view, update status (Available / Booked / Maintenance)
- **Guests**: Register, list, update, delete guests
- **Bookings**: Create booking with auto price calculation, check-out, cancel
- **Dashboard**: Live stats — total rooms, available, guests, bookings, revenue
- **Validations**: Duplicate email check, date validation, room availability check

---

## 🔌 Connecting Frontend to Backend (Next Step)

To make the frontend fully dynamic, add a REST layer using **Spring Boot** or a simple **HttpServer**:

```java
// Example: Add Spring Boot dependency to pom.xml
// Then create @RestController endpoints like:

@GetMapping("/api/rooms")
public List<Room> getRooms() throws SQLException {
    return service.getAllRooms();
}

@PostMapping("/api/bookings")
public Booking createBooking(@RequestBody BookingRequest req) throws SQLException {
    return service.createBooking(...);
}
```

Then in JS, use `fetch('/api/rooms')` to load live data.

---

## 🛠️ Troubleshooting

| Issue | Fix |
|-------|-----|
| `ClassNotFoundException: com.mysql.cj.jdbc.Driver` | Run `mvn clean package` to include the JDBC jar |
| `Access denied for user 'root'` | Update password in `DBConnection.java` |
| `Unknown database 'hotel_management'` | Run `schema.sql` first |
| Frontend shows no data | Frontend uses static demo data; connect via REST for live data |

---

## 📄 License
MIT — free to use and modify.
