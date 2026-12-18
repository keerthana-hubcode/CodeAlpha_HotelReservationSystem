# Hotel Reservation System – Java Project

## Project Overview
The Hotel Reservation System is a console-based Java application designed to manage hotel room bookings and reservations. It allows users to view available rooms, search by room category, book rooms, calculate payment amounts, view booking details, and cancel reservations.

The project uses Object-Oriented Programming (OOP) concepts and file handling to store reservation information.

## Features
- View all available hotel rooms.
- Search rooms by category.
- Three room categories: Standard, Deluxe, and Suite.
- Book rooms by entering guest details.
- Select check-in date and number of nights.
- Automatically calculate the total booking amount.
- Simulate the payment process.
- Generate a unique booking ID.
- View reservation details using the booking ID.
- Cancel existing reservations.
- Store and retrieve booking information using file handling.
- Check room availability for selected dates.

## Room Categories and Pricing

| Room Category | Price Per Night |
|---|---:|
| Standard | ₹1,500 |
| Deluxe | ₹2,500 |
| Suite | ₹4,000 |

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- ArrayList
- Scanner Class
- File Handling
- Exception Handling
- LocalDate API
- UUID for booking ID generation

## How to Run the Project

### Step 1: Install JDK
Install the Java Development Kit (JDK) on your computer.

### Step 2: Open the Project
Open the project folder in Visual Studio Code.

### Step 3: Compile the Program

Open the VS Code terminal and execute:

```bash
javac HotelReservationSystem.java
```

### Step 4: Run the Program

```bash
java HotelReservationSystem
```

## Main Menu

```text
======= HOTEL RESERVATION SYSTEM =======

1. View All Rooms
2. Search and Book Room
3. View Booking Details
4. Cancel Reservation
5. View All Reservations
6. Exit

Enter your choice:
```

## Sample Booking Calculation

```text
Room Category: Standard
Room Number: 101
Price Per Night: Rs. 1500
Number of Nights: 2

Total Amount: Rs. 3000

Payment successful (simulation)!
Room booked successfully!
```

## Working Principle
1. The system displays available hotel rooms and their categories.
2. Users select a room category and enter their check-in date.
3. The application checks room availability for the selected dates.
4. Users enter their name and phone number.
5. The system calculates the total amount based on room price and number of nights.
6. After simulated payment confirmation, a unique booking ID is generated.
7. Booking information is saved in a text file.
8. Users can view or cancel their reservations.

## File Handling
The application uses a file named `reservations.txt` to store booking details. Previously saved reservations are loaded when the application starts.

## Learning Outcomes
- Understanding Object-Oriented Programming concepts.
- Creating and managing Java classes and objects.
- Working with ArrayList collections.
- Implementing room availability checks.
- Handling dates using LocalDate.
- Performing file read and write operations.
- Applying exception handling.
- Developing a menu-driven Java application.

## Project Limitations
- Payment is simulated; no real payment gateway is connected.
- Refunds are not processed automatically.
- Reservation information is stored in a local text file rather than a database.

## Project Information
**Project Name:** Hotel Reservation System  
**Internship:** Java Programming Internship  
**Organization:** CodeAlpha  
**Repository:** CodeAlpha_HotelReservationSystem

## Author
Java Programming Intern – CodeAlpha
