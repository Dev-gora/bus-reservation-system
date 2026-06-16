# 🚌 Bus Reservation System

A console-based bus ticket booking system built in **Java** using core OOP principles — encapsulation, classes, and objects. Runs entirely in the terminal with no external dependencies.

![Java](https://img.shields.io/badge/Java-8+-red?style=flat-square&logo=java)
![Type](https://img.shields.io/badge/Type-Console%20App-blue?style=flat-square)
![OOP](https://img.shields.io/badge/Paradigm-OOP-green?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-purple?style=flat-square)

---

## ✨ Features

- **Book a ticket** — choose a bus, view the seat map, pick a seat, enter passenger name
- **Cancel a ticket** — cancel by Ticket ID, seat is freed automatically
- **Add a bus** — dynamically add new buses with custom route, seats, and fare
- **View all tickets** — list every active booking with full details
- Visual **seat map** showing available and booked seats in a grid layout

---

## 🧱 OOP Structure

| Class | Role |
|---|---|
| `Bus` | Encapsulates bus data — route, seats, fare, booking/cancellation logic |
| `Ticket` | Stores booking details — ticket ID, passenger, seat, fare |
| `bus_reservation` | Main class — menu loop, user input handling, app entry point |

---

## 🚀 Getting Started

### Prerequisites

- Java 8 or above
- Any terminal / command prompt

### Compile & Run

```bash
javac bus_reservation.java
java bus_reservation
```

---

## 🗺 How It Works

On launch, two sample buses are pre-loaded:

| Bus ID | Route | Seats | Fare |
|---|---|---|---|
| B001 | Delhi to Lucknow | 20 | ₹500 |
| B002 | Mumbai to Pune | 15 | ₹300 |

The seat map displays like this:

```
Seat Map (X = Booked)
[1] [2] [X] [4]
[5] [X] [7] [8]
...
```

Each booking generates a unique Ticket ID (`TKT1`, `TKT2`, ...) that can be used to cancel later.

---

## 📋 Menu Options

```
===== BUS RESERVATION SYSTEM =====
1. Book a Ticket
2. Cancel a Ticket
3. Add a Bus
4. Show All Tickets
5. Exit
```

---

## 📁 Project Structure

```
bus_reservation/
└── bus_reservation.java    # All classes in a single file
```

---

## ⚠️ Limitations

- Data is in-memory only — all bookings reset when the program exits
- No file or database persistence
- Single-file structure (intentional for simplicity / academic use)

---

## 👤 Author

**Dev Gora**  
B.Tech CSE @ The NorthCap University  
[GitHub](https://github.com/dev-gora)
