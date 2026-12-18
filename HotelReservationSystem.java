
import java.util.*;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class HotelReservationSystem {

    private static final Scanner sc = new Scanner(System.in);
    private static final String FILE_NAME = "reservations.txt";

    private static final ArrayList<Room> rooms = new ArrayList<>();
    private static final ArrayList<Reservation> reservations = new ArrayList<>();

    // Room class
    static class Room {
        int roomNumber;
        String category;
        double price;

        Room(int roomNumber, String category, double price) {
            this.roomNumber = roomNumber;
            this.category = category;
            this.price = price;
        }

        void display() {
            System.out.printf("%-12d %-12s Rs. %.2f per night%n",
                    roomNumber, category, price);
        }
    }

    // Reservation class
    static class Reservation {
        String bookingId;
        String guestName;
        String phone;
        int roomNumber;
        String category;
        LocalDate checkIn;
        int nights;
        double totalAmount;
        String status;

        Reservation(String bookingId, String guestName, String phone,
                int roomNumber, String category, LocalDate checkIn,
                int nights, double totalAmount, String status) {

            this.bookingId = bookingId;
            this.guestName = guestName;
            this.phone = phone;
            this.roomNumber = roomNumber;
            this.category = category;
            this.checkIn = checkIn;
            this.nights = nights;
            this.totalAmount = totalAmount;
            this.status = status;
        }

        void display() {
            System.out.println("\n========== BOOKING DETAILS ==========");
            System.out.println("Booking ID   : " + bookingId);
            System.out.println("Guest Name   : " + guestName);
            System.out.println("Phone Number : " + phone);
            System.out.println("Room Number  : " + roomNumber);
            System.out.println("Room Type    : " + category);
            System.out.println("Check-in     : " + checkIn);
            System.out.println("Check-out    : " + checkIn.plusDays(nights));
            System.out.println("Total Nights : " + nights);
            System.out.printf("Total Amount : Rs. %.2f%n", totalAmount);
            System.out.println("Status       : " + status);
            System.out.println("=====================================");
        }

        String toFileString() {
            return bookingId + "|" + guestName + "|" + phone + "|"
                    + roomNumber + "|" + category + "|" + checkIn + "|"
                    + nights + "|" + totalAmount + "|" + status;
        }
    }

    // Create hotel rooms
    static void initializeRooms() {
        for (int i = 101; i <= 105; i++) {
            rooms.add(new Room(i, "Standard", 1500));
        }

        for (int i = 201; i <= 204; i++) {
            rooms.add(new Room(i, "Deluxe", 2500));
        }

        for (int i = 301; i <= 302; i++) {
            rooms.add(new Room(i, "Suite", 4000));
        }
    }

    // Load saved reservations from file
    static void loadReservations() {
        Path path = Paths.get(FILE_NAME);

        if (!Files.exists(path)) {
            return;
        }

        try {
            List<String> lines = Files.readAllLines(path);

            for (String line : lines) {
                String[] data = line.split("\\|", -1);

                if (data.length == 9) {
                    Reservation r = new Reservation(
                            data[0], data[1], data[2],
                            Integer.parseInt(data[3]),
                            data[4],
                            LocalDate.parse(data[5]),
                            Integer.parseInt(data[6]),
                            Double.parseDouble(data[7]),
                            data[8]);

                    reservations.add(r);
                }
            }
        } catch (Exception e) {
            System.out.println("Could not load reservation file: "
                    + e.getMessage());
        }
    }

    // Save reservations to file
    static void saveReservations() {
        ArrayList<String> lines = new ArrayList<>();

        for (Reservation r : reservations) {
            lines.add(r.toFileString());
        }

        try {
            Files.write(Paths.get(FILE_NAME), lines);
        } catch (IOException e) {
            System.out.println("Error saving reservations: "
                    + e.getMessage());
        }
    }

    // Check whether two booking periods overlap
    static boolean datesOverlap(LocalDate start1, int nights1,
            LocalDate start2, int nights2) {
        LocalDate end1 = start1.plusDays(nights1);
        LocalDate end2 = start2.plusDays(nights2);

        return start1.isBefore(end2) && start2.isBefore(end1);
    }

    // Check room availability for selected dates
    static boolean isRoomAvailable(Room room, LocalDate checkIn,
            int nights) {
        for (Reservation r : reservations) {
            if (r.roomNumber == room.roomNumber
                    && r.status.equals("CONFIRMED")
                    && datesOverlap(checkIn, nights, r.checkIn, r.nights)) {
                return false;
            }
        }
        return true;
    }

    // View all rooms
    static void viewRooms() {
        System.out.println("\n========== HOTEL ROOMS ==========");
        System.out.printf("%-12s %-12s %s%n",
                "Room Number", "Category", "Price");

        for (Room room : rooms) {
            room.display();
        }
    }

    // Search available rooms
    static ArrayList<Room> searchRooms(String category,
            LocalDate checkIn, int nights) {
        ArrayList<Room> available = new ArrayList<>();

        for (Room room : rooms) {
            if (room.category.equalsIgnoreCase(category)
                    && isRoomAvailable(room, checkIn, nights)) {
                available.add(room);
            }
        }

        return available;
    }

    // Book a room
    static void bookRoom() {
        System.out.println("\n========== ROOM BOOKING ==========");
        System.out.println("1. Standard - Rs. 1500 per night");
        System.out.println("2. Deluxe   - Rs. 2500 per night");
        System.out.println("3. Suite    - Rs. 4000 per night");

        System.out.print("Choose room category: ");
        int choice = readInt();

        String category;

        switch (choice) {
            case 1:
                category = "Standard";
                break;
            case 2:
                category = "Deluxe";
                break;
            case 3:
                category = "Suite";
                break;
            default:
                System.out.println("Invalid category!");
                return;
        }

        System.out.print("Enter check-in date (YYYY-MM-DD): ");
        LocalDate checkIn;

        try {
            checkIn = LocalDate.parse(sc.nextLine().trim());

            if (checkIn.isBefore(LocalDate.now())) {
                System.out.println("Check-in date cannot be in the past.");
                return;
            }
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            return;
        }

        System.out.print("Enter number of nights: ");
        int nights = readInt();

        if (nights <= 0 || nights > 365) {
            System.out.println("Enter a valid number of nights (1-365).");
            return;
        }

        ArrayList<Room> available = searchRooms(category, checkIn, nights);

        if (available.isEmpty()) {
            System.out.println("Sorry! No rooms are available for these dates.");
            return;
        }

        System.out.println("\nAvailable rooms:");
        for (Room room : available) {
            room.display();
        }

        System.out.print("Enter room number to book: ");
        int roomNumber = readInt();

        Room selectedRoom = null;

        for (Room room : available) {
            if (room.roomNumber == roomNumber) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Invalid room selection!");
            return;
        }

        System.out.print("Enter guest name: ");
        String name = sc.nextLine().trim().replace("|", "/");

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine().trim().replace("|", "/");

        if (name.isEmpty() || phone.isEmpty()) {
            System.out.println("Guest name and phone are required.");
            return;
        }

        double total = selectedRoom.price * nights;

        System.out.println("\n========== PAYMENT ==========");
        System.out.println("Guest Name : " + name);
        System.out.println("Room       : " + roomNumber);
        System.out.println("Category   : " + category);
        System.out.println("Nights     : " + nights);
        System.out.printf("Total      : Rs. %.2f%n", total);

        System.out.print("Proceed with simulated payment? (yes/no): ");
        String payment = sc.nextLine().trim();

        if (!payment.equalsIgnoreCase("yes")) {
            System.out.println("Payment cancelled. Room not booked.");
            return;
        }

        // Recheck availability before confirming
        if (!isRoomAvailable(selectedRoom, checkIn, nights)) {
            System.out.println("Sorry! This room is no longer available.");
            return;
        }

        String bookingId = "HTL" +
                UUID.randomUUID().toString()
                        .substring(0, 8).toUpperCase();

        Reservation reservation = new Reservation(
                bookingId, name, phone, roomNumber, category,
                checkIn, nights, total, "CONFIRMED");

        reservations.add(reservation);
        saveReservations();

        System.out.println("\nPayment successful (simulation)!");
        System.out.println("Room booked successfully!");
        reservation.display();
    }

    // View booking by ID
    static void viewBooking() {
        System.out.print("\nEnter booking ID: ");
        String id = sc.nextLine().trim();

        for (Reservation r : reservations) {
            if (r.bookingId.equalsIgnoreCase(id)) {
                r.display();
                return;
            }
        }

        System.out.println("Booking ID not found.");
    }

    // Cancel booking
    static void cancelBooking() {
        System.out.print("\nEnter booking ID to cancel: ");
        String id = sc.nextLine().trim();

        for (Reservation r : reservations) {
            if (r.bookingId.equalsIgnoreCase(id)) {
                if (!r.status.equals("CONFIRMED")) {
                    System.out.println("This booking is already cancelled.");
                    return;
                }

                r.status = "CANCELLED";
                saveReservations();

                System.out.println("Reservation cancelled successfully.");
                System.out.println("Payment refund is not processed in this demo.");
                return;
            }
        }

        System.out.println("Booking ID not found.");
    }

    // View all bookings
    static void viewAllBookings() {
        System.out.println("\n========== ALL RESERVATIONS ==========");

        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        for (Reservation r : reservations) {
            r.display();
        }
    }

    // Read integer safely
    static int readInt() {
        try {
            int value = Integer.parseInt(sc.nextLine().trim());
            return value;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Main method
    public static void main(String[] args) {
        initializeRooms();
        loadReservations();

        System.out.println("==================================");
        System.out.println("     HOTEL RESERVATION SYSTEM");
        System.out.println("==================================");

        while (true) {
            System.out.println("\n1. View All Rooms");
            System.out.println("2. Search and Book Room");
            System.out.println("3. View Booking Details");
            System.out.println("4. Cancel Reservation");
            System.out.println("5. View All Reservations");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");
            int choice = readInt();

            switch (choice) {
                case 1:
                    viewRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    viewBooking();
                    break;
                case 4:
                    cancelBooking();
                    break;
                case 5:
                    viewAllBookings();
                    break;
                case 6:
                    saveReservations();
                    System.out.println("Thank you for using our hotel system!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
