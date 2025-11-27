# Object-Oriented Designs (OODs)

## Overview
This repository contains two Java projects implementing Object-Oriented Design concepts:

1. **Call Taxi Booking System**  
2. **Flight Booking System**  

Both systems demonstrate OOP principles such as **classes, objects, encapsulation, and modularity** while solving real-world problems.

---

## 1. Call Taxi Booking System

### Description
A simple call taxi booking system where customers can book taxis between six points (A–F) on a straight line. Taxis are allocated based on **availability, proximity, and earnings**.

### Features
- Supports **any number of taxis** (default 4).  
- **Six points** (A–F), 15 km apart each.  
- **Travel time:** 1 hour between adjacent points.  
- **Taxi fare:**
  - ₹100 minimum for the first 5 km  
  - ₹10 per km for remaining distance  
- **Taxi allocation rules:**
  - Free taxi at pickup point is preferred.  
  - If none, nearest free taxi is allocated.  
  - If multiple taxis are equally close, taxi with lower earnings is allocated.  
- Booking rejected if no taxi is free at requested time.  
- Fare is calculated from **pickup to drop point only**.  
- All taxis start at point A.

---

## 2. Flight Booking System

### Description
A flight booking system where users can book and cancel tickets, with automatic ticket price adjustments and detailed passenger tracking.

### Features
1. **Booking Tickets**
   - Each flight has **50 seats** initially.  
   - User provides flight ID, booking ID, number of seats, and passenger details (name and age).  
   - Ticket price:
     - Starting price: ₹5000 per seat  
     - Increases by ₹200 per successful booking  

2. **Cancel Tickets**
   - Cancel tickets using Booking ID.  
   - Refund issued for canceled seats.  
   - Ticket price **reduces by ₹200 per canceled seat**.  

3. **Print Flight Details**
   - Displays flight ID, available seats, and all bookings.  
   - Booking details include Booking ID, number of seats, cost, and passenger info.

---

## License
This repository is for **educational purposes** and can be freely modified.  
