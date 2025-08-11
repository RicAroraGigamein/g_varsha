// public class OverLoadingDemo {
    
// }

// Scenario
// We’re building a Smart Travel Booking System.
// A BookingManager class handles flight, hotel, and car rentals, but the way a booking is made can vary depending on the details the user provides.

// We’ll overload the book method to handle:

// Flight booking — using passenger name and destination.

// Flight booking — with extra parameters like passenger name, destination, and travel date.

// Hotel booking — using customer name, hotel name, and nights.

// Car rental booking — using customer name, car type, and rental days.

// Group booking — where multiple passengers are sent as an array.
import java.util.Arrays;
import java.time.LocalDate;

class BookingManager {

    // 1. Flight booking (basic)
    public void book(String passengerName, String destination) {
        System.out.println("Flight booked for " + passengerName +
                " to " + destination);
    }

    // 2. Flight booking (with travel date)
    public void book(String passengerName, String destination, LocalDate travelDate) {
        System.out.println("Flight booked for " + passengerName +
                " to " + destination + " on " + travelDate);
    }

    // 3. Hotel booking
    public void book(String customerName, String hotelName, int nights) {
        System.out.println("Hotel booked for " + customerName +
                " at " + hotelName + " for " + nights + " nights");
    }

    // 4. Car rental booking
    public void book(String customerName, String carType, double rentalDays) {
        System.out.println("Car rental booked for " + customerName +
                ": " + carType + " for " + rentalDays + " days");
    }

    // 5. Group booking for flights
    public void book(String[] passengerNames, String destination) {
        System.out.println("Group flight booked for " +
                Arrays.toString(passengerNames) + " to " + destination);
    }
}

public class OverLoadingDemo {
    public static void main(String[] args) {
        BookingManager bm = new BookingManager();

        // Single passenger - basic flight booking
        bm.book("Alice", "Paris");

        // Flight booking with date
        bm.book("Bob", "London", LocalDate.of(2025, 9, 15));

        // Hotel booking
        bm.book("Charlie", "Grand Hyatt", 5);

        // Car rental booking
        bm.book("Diana", "SUV", 3.5);

        // Group booking
        String[] group = {"Eve", "Frank", "Grace"};
        bm.book(group, "Tokyo");
    }
}

