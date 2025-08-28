import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

// ------------------------- EXCEPTIONS -------------------------
class InsufficientStockException extends Exception {
    public InsufficientStockException(String message) { super(message); }
}

class PaymentFailedException extends Exception {
    public PaymentFailedException(String message) { super(message); }
}

// ------------------------- ABSTRACT CLASSES -------------------------
abstract class User {
    private final String id;
    private String name;
    private String email;

    public User(String id, String name, String email) {
        this.id = id; this.name = name; this.email = email;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public abstract void showDashboard();
}

// ------------------------- INTERFACES -------------------------
interface Payment {
    boolean pay(double amount) throws PaymentFailedException;
}

// ------------------------- CONCRETE CLASSES -------------------------
class Buyer extends User {
    private final List<Order> orderHistory = new ArrayList<>();
    private final List<Product> cart = new ArrayList<>();

    public Buyer(String id, String name, String email) { super(id, name, email); }

    public void addToCart(Product p) { cart.add(p); }
    public void clearCart() { cart.clear(); }

    public List<Product> getCart() { return cart; }
    public List<Order> getOrderHistory() { return orderHistory; }

    public void placeOrder(Payment payment) throws PaymentFailedException, InsufficientStockException {
        if(cart.isEmpty()) throw new IllegalStateException("Cart is empty");
        double total = cart.stream().mapToDouble(Product::getPrice).sum();

        if(payment.pay(total)) {
            Order order = new Order(this, new ArrayList<>(cart));
            orderHistory.add(order);
            cart.forEach(Product::reduceStock);
            cart.clear();
            System.out.println("Order placed successfully by " + getName() + " | Total: " + total);
        }
    }

    @Override
    public void showDashboard() {
        System.out.println("Buyer Dashboard for " + getName());
        System.out.println("Order History Count: " + orderHistory.size());
    }
}

class Seller extends User {
    private final List<Product> products = new ArrayList<>();
    public Seller(String id, String name, String email) { super(id, name, email); }
    public void addProduct(Product p) { products.add(p); }
    public List<Product> getProducts() { return products; }

    @Override
    public void showDashboard() {
        System.out.println("Seller Dashboard for " + getName());
        System.out.println("Products Listed: " + products.size());
    }
}

// ------------------------- PRODUCT -------------------------
class Product {
    private final String id;
    private final String name;
    private final double price;
    private int stock;

    public Product(String id, String name, double price, int stock) {
        this.id = id; this.name = name; this.price = price; this.stock = stock;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public synchronized void reduceStock() {
        if(stock <= 0) throw new RuntimeException("Out of stock");
        stock--;
    }

    public int getStock() { return stock; }

    @Override
    public String toString() {
        return name + " | Price: " + price + " | Stock: " + stock;
    }
}

// ------------------------- ORDER -------------------------
class Order {
    private static int counter = 1;
    private final String orderId;
    private final Buyer buyer;
    private final List<Product> products;

    public Order(Buyer buyer, List<Product> products) {
        this.orderId = "O" + counter++;
        this.buyer = buyer;
        this.products = products;
    }

    public String getOrderId() { return orderId; }
    public Buyer getBuyer() { return buyer; }
    public List<Product> getProducts() { return products; }

    @Override
    public String toString() {
        return "OrderId: " + orderId + " | Buyer: " + buyer.getName() + " | Products: " +
                products.stream().map(Product::getName).collect(Collectors.joining(", "));
    }
}

// ------------------------- PAYMENT -------------------------
class CreditCardPayment implements Payment {
    @Override
    public boolean pay(double amount) throws PaymentFailedException {
        if(amount > 10000) throw new PaymentFailedException("Credit limit exceeded!");
        return true;
    }
}

class WalletPayment implements Payment {
    private double balance;
    public WalletPayment(double balance) { this.balance = balance; }

    @Override
    public boolean pay(double amount) throws PaymentFailedException {
        if(balance < amount) throw new PaymentFailedException("Insufficient wallet balance!");
        balance -= amount;
        return true;
    }
}

// ------------------------- MULTITHREADING SIMULATION -------------------------
class BookingTask implements Runnable {
    private final Buyer buyer;
    private final Payment payment;

    public BookingTask(Buyer buyer, Payment payment) {
        this.buyer = buyer; this.payment = payment;
    }

    @Override
    public void run() {
        try {
            buyer.placeOrder(payment);
        } catch(Exception e) {
            System.out.println("Booking failed for " + buyer.getName() + ": " + e.getMessage());
        }
    }
}

// ------------------------- MAIN -------------------------
public class ShopEaseApp {
    public static final int MAX_PRODUCTS = 1000; // example of final/static usage

    public static void main(String[] args) throws InterruptedException {
        // Sellers
        Seller seller1 = new Seller("S1", "Alice", "alice@sellers.com");
        seller1.addProduct(new Product("P1", "Laptop", 800, 5));
        seller1.addProduct(new Product("P2", "Phone", 500, 10));

        Seller seller2 = new Seller("S2", "Bob", "bob@sellers.com");
        seller2.addProduct(new Product("P3", "Headphones", 50, 20));

        // Buyers
        Buyer buyer1 = new Buyer("B1", "Richa", "richa@buyers.com");
        buyer1.addToCart(seller1.getProducts().get(0)); // Laptop
        buyer1.addToCart(seller2.getProducts().get(0)); // Headphones

        Buyer buyer2 = new Buyer("B2", "Amit", "amit@buyers.com");
        buyer2.addToCart(seller1.getProducts().get(1)); // Phone

        // Multithreading booking
        ExecutorService executor = Executors.newFixedThreadPool(2);
        executor.submit(new BookingTask(buyer1, new CreditCardPayment()));
        executor.submit(new BookingTask(buyer2, new WalletPayment(1000)));

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        // Streams & analytics
        List<Order> allOrders = new ArrayList<>();
        allOrders.addAll(buyer1.getOrderHistory());
        allOrders.addAll(buyer2.getOrderHistory());

        System.out.println("\nAll Orders Summary:");
        allOrders.stream()
                .forEach(System.out::println);

        System.out.println("\nHigh-Value Products (Price > 500):");
        seller1.getProducts().stream()
                .filter(p -> p.getPrice() > 500)
                .forEach(System.out::println);
    }
}
