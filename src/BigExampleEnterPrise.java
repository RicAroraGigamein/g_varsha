import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.*;

// ---------- Exceptions ----------
class SeatUnavailableException extends Exception {
    public SeatUnavailableException(String msg) { super(msg); }
}
class DuplicateBookingException extends Exception {
    public DuplicateBookingException(String msg) { super(msg); }
}
class PaymentFailedException extends Exception {
    public PaymentFailedException(String msg) { super(msg); }
}

// ---------- Encapsulated domain classes ----------
final class Passenger {
    private final String passengerId;
    private final String name;
    private final int age;

    public Passenger(String passengerId, String name, int age) {
        this.passengerId = passengerId;
        this.name = name;
        this.age = age;
    }
    public String getPassengerId() { return passengerId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    @Override public String toString() { return name + " (" + passengerId + ")"; }
}

final class Ticket {
    private final String ticketId;
    private final String airlineCode;
    private final String flightNumber;
    private final String seat;
    private final Passenger passenger;
    private final double amountPaid;

    public Ticket(String ticketId, String airlineCode, String flightNumber, String seat, Passenger passenger, double amountPaid) {
        this.ticketId = ticketId;
        this.airlineCode = airlineCode;
        this.flightNumber = flightNumber;
        this.seat = seat;
        this.passenger = passenger;
        this.amountPaid = amountPaid;
    }
    public String getTicketId() { return ticketId; }
    public String getAirlineCode() { return airlineCode; }
    public String getFlightNumber() { return flightNumber; }
    public String getSeat() { return seat; }
    public Passenger getPassenger() { return passenger; }
    public double getAmountPaid() { return amountPaid; }
    @Override public String toString() {
        return "Ticket{" + ticketId + ", " + airlineCode + "-" + flightNumber + ", seat=" + seat +
               ", pax=" + passenger + ", paid=" + amountPaid + "}";
    }
}

// ---------- Users (Abstract + Inheritance + Overriding) ----------
abstract class User {
    protected final String userId;
    protected final String role;
    protected User(String userId, String role) { this.userId = userId; this.role = role; }
    public abstract void displayRole();
}
class Admin extends User {
    public Admin(String id) { super(id, "Admin"); }
    @Override public void displayRole() { System.out.println("[Admin] " + userId + " manages airlines & flights."); }
}
class Staff extends User {
    public Staff(String id) { super(id, "Staff"); }
    @Override public void displayRole() { System.out.println("[Staff] " + userId + " handles operations & boarding."); }
}
class PassengerUser extends User {
    public PassengerUser(String id) { super(id, "Passenger"); }
    @Override public void displayRole() { System.out.println("[Passenger] " + userId + " books and travels."); }
}

// ---------- Interfaces ----------
interface Bookable {
    Ticket book(Passenger passenger) throws SeatUnavailableException, DuplicateBookingException, PaymentFailedException;
    Ticket book(Passenger passenger, String preferredSeat) throws SeatUnavailableException, DuplicateBookingException, PaymentFailedException; // Overloading
    void cancel(String passengerId) throws Exception;
}
interface PaymentStrategy {
    void charge(String reference, double amount) throws PaymentFailedException;
}

// ---------- Payment Strategies (Strategy Pattern) ----------
class CardPayment implements PaymentStrategy {
    @Override public void charge(String reference, double amount) throws PaymentFailedException {
        // pretend to call gateway
        if (amount <= 0) throw new PaymentFailedException("Invalid amount");
        // Simulate occasional failure
        if (reference.hashCode() % 13 == 0) throw new PaymentFailedException("Card declined");
    }
}
class WalletPayment implements PaymentStrategy {
    @Override public void charge(String reference, double amount) throws PaymentFailedException {
        // Wallet has daily cap; simulate random fail
        if (amount > 200000) throw new PaymentFailedException("Wallet limit exceeded");
    }
}

// ---------- Flight with concurrency-safe seat inventory ----------
class Flight implements Bookable {
    public static final int DEFAULT_ROWS = 10;
    public static final int SEATS_PER_ROW = 6; // A-F
    public static final double BASE_FARE = 9999.0;

    private final String airlineCode;
    private final String flightNumber;
    private final Map<String, Boolean> seatInventory; // seat->available?
    private final List<Passenger> bookingOrder;       // ArrayList wrapped as synchronized list (preserve booking order)
    private final Set<String> bookedPassengerIds;     // prevent dup bookings
    private final Map<String, Ticket> ticketsByPassenger; // PassengerID -> Ticket
    private final PaymentStrategy paymentStrategy;

    private final Lock lock = new ReentrantLock(true); // fair lock
    private volatile boolean closed = false;

    public Flight(String airlineCode, String flightNumber, PaymentStrategy paymentStrategy) {
        this.airlineCode = airlineCode;
        this.flightNumber = flightNumber;
        this.paymentStrategy = paymentStrategy;
        this.seatInventory = new ConcurrentHashMap<>();
        this.bookingOrder = Collections.synchronizedList(new ArrayList<>());
        this.bookedPassengerIds = ConcurrentHashMap.newKeySet();
        this.ticketsByPassenger = new ConcurrentHashMap<>();
        initSeats(DEFAULT_ROWS, SEATS_PER_ROW);
    }

    private void initSeats(int rows, int perRow) {
        for (int r = 1; r <= rows; r++) {
            for (int i = 0; i < perRow; i++) {
                char seat = (char) ('A' + i);
                seatInventory.put(r + String.valueOf(seat), true);
            }
        }
    }

    public String getAirlineCode() { return airlineCode; }
    public String getFlightNumber() { return flightNumber; }

    private String autoAssignSeat() throws SeatUnavailableException {
        for (Map.Entry<String, Boolean> e : seatInventory.entrySet()) {
            if (Boolean.TRUE.equals(e.getValue())) return e.getKey();
        }
        throw new SeatUnavailableException("No seats available");
    }

    private void markSeat(String seat, boolean available) {
        seatInventory.put(seat, available);
    }

    private double dynamicFare() {
        // Simple dynamic pricing: fewer seats -> higher fare
        long available = seatInventory.values().stream().filter(b -> b).count();
        long total = seatInventory.size();
        double loadFactor = 1.0 - (available * 1.0 / total);
        return BASE_FARE * (1.0 + loadFactor); // up to ~2x
    }

    @Override
    public Ticket book(Passenger passenger) throws SeatUnavailableException, DuplicateBookingException, PaymentFailedException {
        return internalBook(passenger, null);
    }

    @Override
    public Ticket book(Passenger passenger, String preferredSeat) throws SeatUnavailableException, DuplicateBookingException, PaymentFailedException {
        return internalBook(passenger, preferredSeat);
    }

    private Ticket internalBook(Passenger passenger, String preferredSeat)
            throws SeatUnavailableException, DuplicateBookingException, PaymentFailedException {
        if (closed) throw new SeatUnavailableException("Booking closed for " + flightNumber);
        lock.lock();
        try {
            if (bookedPassengerIds.contains(passenger.getPassengerId())) {
                throw new DuplicateBookingException("Passenger already booked: " + passenger.getPassengerId());
            }

            String seatToAssign;
            if (preferredSeat != null) {
                Boolean available = seatInventory.get(preferredSeat);
                if (available == null || !available) throw new SeatUnavailableException("Preferred seat unavailable: " + preferredSeat);
                seatToAssign = preferredSeat;
            } else {
                seatToAssign = autoAssignSeat();
            }

            double fare = dynamicFare();
            String paymentRef = airlineCode + "-" + flightNumber + "-" + passenger.getPassengerId();
            paymentStrategy.charge(paymentRef, fare); // may throw PaymentFailedException

            // Commit booking
            markSeat(seatToAssign, false);
            bookingOrder.add(passenger);
            bookedPassengerIds.add(passenger.getPassengerId());
            Ticket t = new Ticket(UUID.randomUUID().toString(), airlineCode, flightNumber, seatToAssign, passenger, fare);
            ticketsByPassenger.put(passenger.getPassengerId(), t);
            return t;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void cancel(String passengerId) throws Exception {
        lock.lock();
        try {
            Ticket t = ticketsByPassenger.remove(passengerId);
            if (t == null) throw new Exception("No ticket for passenger " + passengerId);
            markSeat(t.getSeat(), true);
            bookedPassengerIds.remove(passengerId);
            bookingOrder.removeIf(p -> p.getPassengerId().equals(passengerId));
        } finally {
            lock.unlock();
        }
    }

    public void closeBooking() { closed = true; }

    public List<Passenger> getBookingOrderSnapshot() {
        synchronized (bookingOrder) { return new ArrayList<>(bookingOrder); }
    }

    public Map<String, Ticket> getTicketsSnapshot() {
        return new HashMap<>(ticketsByPassenger);
    }
}

// ---------- Airline aggregates unique flights (HashSet for unique flight numbers) ----------
class Airline {
    private final String code;
    private final String name;
    private final Set<String> flightNumbers = new HashSet<>();
    private final Map<String, Flight> flights = new ConcurrentHashMap<>();

    public Airline(String code, String name) {
        this.code = code; this.name = name;
    }
    public String getCode() { return code; }

    public synchronized void addFlight(String flightNumber, PaymentStrategy strategy) {
        if (!flightNumbers.add(flightNumber)) {
            throw new IllegalArgumentException("Duplicate flight " + flightNumber + " for airline " + code);
        }
        flights.put(flightNumber, new Flight(code, flightNumber, strategy));
    }

    public Flight getFlight(String flightNumber) {
        Flight f = flights.get(flightNumber);
        if (f == null) throw new IllegalArgumentException("Unknown flight " + flightNumber);
        return f;
    }
}

// ---------- Reservation Engine (uses ArrayList, HashSet, HashMap across objects) ----------
class ReservationEngine {
    // PassengerID -> TicketDetails across the whole system (HashMap)
    private final ConcurrentMap<String, Ticket> globalTickets = new ConcurrentHashMap<>();

    public Ticket book(Airline airline, String flightNo, Passenger pax, String preferredSeat) throws Exception {
        Flight f = airline.getFlight(flightNo);
        Ticket t = (preferredSeat == null) ? f.book(pax) : f.book(pax, preferredSeat);
        globalTickets.put(pax.getPassengerId(), t);
        return t;
    }

    public void cancel(Airline airline, String flightNo, String passengerId) throws Exception {
        Flight f = airline.getFlight(flightNo);
        f.cancel(passengerId);
        globalTickets.remove(passengerId);
    }

    public Ticket findTicket(String passengerId) { return globalTickets.get(passengerId); }
}

// ---------- Demo / Simulation ----------
public class BigExampleEnterPrise {
    public static void main(String[] args) throws Exception {
        // Users
        User admin = new Admin("ADM-001");
        User ops  = new Staff("OPS-007");
        User traveler = new PassengerUser("USR-901");
        admin.displayRole(); ops.displayRole(); traveler.displayRole();

        // Airlines + flights
        Airline sky = new Airline("SKY", "SkySecure Airlines");
        sky.addFlight("AI203", new CardPayment());
        sky.addFlight("AI207", new WalletPayment());

        ReservationEngine engine = new ReservationEngine();

        // Create passengers
        List<Passenger> paxList = Arrays.asList(
            new Passenger("P001", "Alice", 28),
            new Passenger("P002", "Bob", 34),
            new Passenger("P003", "Chen", 22),
            new Passenger("P004", "Dia", 29),
            new Passenger("P005", "Evan", 31),
            new Passenger("P006", "Fatima", 27),
            new Passenger("P007", "Gopal", 26),
            new Passenger("P008", "Hana", 24),
            new Passenger("P009", "Ivan", 33),
            new Passenger("P010", "Jia", 21)
        );

        // Concurrent booking simulation on a single flight (AI203)
        ExecutorService pool = Executors.newFixedThreadPool(6);
        List<Future<?>> tasks = new ArrayList<>();

        // Mix of auto seat and preferred seat bookings to exercise overloading + locking
        String[] preferred = {"1A", "1B", "1C", "2A", "2B", "2C", null, null, "3A", "3B"};

        for (int i = 0; i < paxList.size(); i++) {
            final int idx = i;
            tasks.add(pool.submit(() -> {
                Passenger p = paxList.get(idx);
                String pref = preferred[idx];
                try {
                    Ticket t = engine.book(sky, "AI203", p, pref);
                    System.out.println("[BOOKED] " + t);
                } catch (DuplicateBookingException | SeatUnavailableException | PaymentFailedException e) {
                    System.out.println("[FAILED] " + p.getPassengerId() + ": " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("[ERROR] " + p.getPassengerId() + ": " + e.getMessage());
                }
            }));
        }

        // Wait for all
        for (Future<?> f : tasks) f.get();
        pool.shutdown();

        // Show booking order snapshot & tickets
        Flight ai203 = sky.getFlight("AI203");
        System.out.println("\n--- Booking Order (AI203) ---");
        ai203.getBookingOrderSnapshot().forEach(System.out::println);

        System.out.println("\n--- Tickets (AI203) ---");
        ai203.getTicketsSnapshot().values().forEach(System.out::println);

        // Try a duplicate booking to show exception handling
        try {
            engine.book(sky, "AI203", paxList.get(0), null);
        } catch (Exception e) {
            System.out.println("\n[EXPECTED DUP BOOK] " + e.getMessage());
        }

        // Cancellation demo (if someone got a seat)
        Ticket any = engine.findTicket("P002");
        if (any != null) {
            System.out.println("\nCancelling " + any.getPassenger().getPassengerId());
            engine.cancel(sky, any.getFlightNumber(), any.getPassenger().getPassengerId());
            System.out.println("Cancelled. Seat reopened: " + any.getSeat());
        }

        // Book on another flight (AI207, Wallet payment)
        try {
            Ticket t2 = engine.book(sky, "AI207", new Passenger("P999", "Zoya", 30), "1A");
            System.out.println("\n[BOOKED OTHER FLIGHT] " + t2);
        } catch (Exception e) {
            System.out.println("[FAILED OTHER FLIGHT] " + e.getMessage());
        }

        System.out.println("\nDone.");
    }
}
