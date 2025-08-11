


// abstract class Vehicle {
//     String brand;

//     Vehicle(String brand) {
//         this.brand = brand;
//     }

//     // Abstract method (no body)
//     abstract void startEngine();

//     // Concrete method
//     void displayBrand() {
//         System.out.println("Brand: " + brand);
//     }
// }

// class Car extends Vehicle {
//     Car(String brand) {
//         super(brand);
//     }

//     @Override
//     void startEngine() {
//         System.out.println("Car engine started with key.");
//     }
// }

// class Bike extends Vehicle {
//     Bike(String brand) {
//         super(brand);
//     }

//     @Override
//     void startEngine() {
//         System.out.println("Bike engine started with kick.");
//     }
// }

// public class AbstractDemo {
//     public static void main(String[] args) {
//         Vehicle v1 = new Car("Toyota");
//         Vehicle v2 = new Bike("Yamaha");

//         v1.displayBrand();
//         v1.startEngine();

//         v2.displayBrand();
//         v2.startEngine();
//     }
// }



// Scenario: Online Food Delivery System
// Imagine we are building a Zomato/Swiggy-like app.
// We have different types of deliveries — Bike Delivery, Car Delivery, and Drone Delivery.

// Common things for all deliveries:

// Every delivery has an order ID

// Every delivery has a method to pickup food

// Every delivery has a method to deliver food

// But here’s the twist:

// The way food is delivered is different for each vehicle (bike rider vs car driver vs drone).

// We don’t want anyone to create an object of the general "Delivery" type, because it’s incomplete — we always need a specific delivery method.

// Abstract Class
abstract class Delivery {
    protected String orderId;

    // Constructor
    public Delivery(String orderId) {
        this.orderId = orderId;
    }

    // Common method for all deliveries
    public void pickupFood() {
        System.out.println("Order " + orderId + " picked up from restaurant.");
    }

    // Abstract method (must be implemented by subclasses)
    public abstract void deliverFood();
}

// Bike Delivery Class
class BikeDelivery extends Delivery {
    public BikeDelivery(String orderId) {
        super(orderId);
    }

    @Override
    public void deliverFood() {
        System.out.println("Order " + orderId + " delivered by bike.");
    }
}

// Car Delivery Class
class CarDelivery extends Delivery {
    public CarDelivery(String orderId) {
        super(orderId);
    }

    @Override
    public void deliverFood() {
        System.out.println("Order " + orderId + " delivered by car.");
    }
}

// Drone Delivery Class
class DroneDelivery extends Delivery {
    public DroneDelivery(String orderId) {
        super(orderId);
    }

    @Override
    public void deliverFood() {
        System.out.println("Order " + orderId + " delivered by drone through aerial route.");
    }
}

// Main class to test
public class AbstractDemo {
    public static void main(String[] args) {
        Delivery d1 = new BikeDelivery("ORD101");
        d1.pickupFood();
        d1.deliverFood();

        System.out.println();

        Delivery d2 = new CarDelivery("ORD102");
        d2.pickupFood();
        d2.deliverFood();

        System.out.println();

        Delivery d3 = new DroneDelivery("ORD103");
        d3.pickupFood();
        d3.deliverFood();

        // ❌ The below line will give an error (cannot create object of abstract class)
        // Delivery d4 = new Delivery("ORD104");
    }
}
