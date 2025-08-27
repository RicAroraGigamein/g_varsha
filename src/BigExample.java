// Flight Reservation System – Complex Scenario
// Problem Statement

// We are designing a Flight Reservation System for an airline company. The system must:

// Allow passengers to book flights.

// Maintain a list of passengers per flight in booking order.

// Ensure unique flight numbers (no duplicates).

// Store and retrieve ticket details by PassengerID.

// Support different types of users (Admin, Staff, Passenger).

// Handle exceptions (e.g., seat full, invalid passenger, duplicate booking).

// Demonstrate OOP features like encapsulation, inheritance, interfaces, abstract classes, overloading, overriding, final, static, etc.


import java.util.*;

// Encapsulation
class Passenger {
    private String passengerId;
    private String name;
    private int age;

    public Passenger(String passengerId, String name, int age) {
        this.passengerId = passengerId;
        this.name = name;
        this.age = age;
    }

    // Getters & Setters
    public String getPassengerId() { return passengerId; }
    public String getName() { return name; }
    public int getAge() { return age; }
}

// Abstract Class
abstract class User {
    String userId;
    String role;
    
    public User(String userId, String role) {
        this.userId = userId;
        this.role = role;
    }

    public abstract void displayRole();
}

// Inheritance + Overriding
class Admin extends User {
    public Admin(String id) { super(id, "Admin"); }

    @Override
    public void displayRole() {
        System.out.println("I am an Admin. I manage flights.");
    }
}

class PassengerUser extends User {
    public PassengerUser(String id) { super(id, "Passenger"); }

    @Override
    public void displayRole() {
        System.out.println("I am a Passenger. I can book flights.");
    }
}

// Interface
interface Bookable {
    void bookTicket(String flightNumber, Passenger passenger) throws Exception;
    void cancelTicket(String flightNumber, String passengerId) throws Exception;
}

// Flight Class
class Flight implements Bookable {
    private String flightNumber;
    private ArrayList<Passenger> passengerList = new ArrayList<>();
    private HashSet<String> bookedPassengerIds = new HashSet<>();
    private static final int MAX_SEATS = 3; // Example
    private static int totalPassengers = 0;

    public Flight(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    // Overloading
    public void bookTicket(String flightNumber, Passenger passenger) throws Exception {
        if(passengerList.size() >= MAX_SEATS) {
            throw new Exception("Seats Full for flight " + flightNumber);
        }
        if(bookedPassengerIds.contains(passenger.getPassengerId())) {
            throw new Exception("Duplicate Booking for passenger " + passenger.getName());
        }
        passengerList.add(passenger);
        bookedPassengerIds.add(passenger.getPassengerId());
        totalPassengers++;
        System.out.println("Booked ticket for " + passenger.getName() + " on flight " + flightNumber);
    }

    // Overloading with SeatType
    public void bookTicket(String flightNumber, Passenger passenger, String seatType) throws Exception {
        bookTicket(flightNumber, passenger);
        System.out.println("Seat type: " + seatType);
    }

    // Cancel Ticket
    public void cancelTicket(String flightNumber, String passengerId) throws Exception {
        boolean removed = passengerList.removeIf(p -> p.getPassengerId().equals(passengerId));
        if(!removed) {
            throw new Exception("Passenger not found!");
        }
        bookedPassengerIds.remove(passengerId);
        System.out.println("Cancelled ticket for passenger: " + passengerId);
    }

    public static int getTotalPassengers() {
        return totalPassengers;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Cleaning up Flight object for flight " + flightNumber);
    }
}

// Driver Class
public class BigExample {
    public static void main(String[] args) {
        try {
            HashSet<String> flightNumbers = new HashSet<>();
            HashMap<String, String> ticketDetails = new HashMap<>();
            
            flightNumbers.add("AI101");
            flightNumbers.add("AI102");

            Flight flight1 = new Flight("AI101");

            Passenger p1 = new Passenger("P001", "Alice", 28);
            Passenger p2 = new Passenger("P002", "Bob", 34);

            flight1.bookTicket("AI101", p1);
            flight1.bookTicket("AI101", p2, "Business Class");

            ticketDetails.put(p1.getPassengerId(), "AI101 - Seat 1A");
            ticketDetails.put(p2.getPassengerId(), "AI101 - Seat 2B");

            System.out.println("Ticket Map: " + ticketDetails);

            // Cancel Ticket
            flight1.cancelTicket("AI101", "P001");

            System.out.println("Total Passengers Booked: " + Flight.getTotalPassengers());

            // Inheritance + Polymorphism
            User admin = new Admin("A001");
            User passengerUser = new PassengerUser("PUser01");
            admin.displayRole();
            passengerUser.displayRole();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
