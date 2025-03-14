// // class Order {
// //     private String orderID;
// //     private String customerName;

// //     public Order(String orderID, String customerName) {
// //         this.orderID = orderID;
// //         this.customerName = customerName;
// //     }

// //     public String getOrderID() {
// //         return orderID;
// //     }

// //     public String getCustomerName() {
// //         return customerName;
// //     }
// // }

// // class OrderProcessor extends Thread {
// //     private Order order;

// //     OrderProcessor(Order order) {
// //         this.order = order;
// //     }

// //     public void run() {
// //         System.out.println("\n📢 Push Notification: " + order.getCustomerName() + ", your order " + order.getOrderID() + " has been placed successfully!");

// //         System.out.println("🔄 Processing order for " + order.getCustomerName() + " (Order ID: " + order.getOrderID() + ")...");
// //         try {
// //             Thread.sleep(3000); // Simulating processing time
// //         } catch (InterruptedException e) {
// //             System.out.println(e);
// //         }
// //         System.out.println("✅ Order Completed: " + order.getCustomerName() + " (Order ID: " + order.getOrderID() + ")");

// //         System.out.println("📢 Push Notification: " + order.getCustomerName() + ", your order " + order.getOrderID() + " has been processed successfully!\n");
// //     }
// // }

// // public class ECommerceSystem {
// //     public static void main(String[] args) {
// //         // Customers placing orders
// //         Order order1 = new Order("ORD123", "Person 1");
// //         Order order2 = new Order("ORD124", "Person 2");
// //         Order order3 = new Order("ORD125", "Person 3");

// //         // Processing orders using multiple threads
// //         OrderProcessor processor1 = new OrderProcessor(order1);
// //         OrderProcessor processor2 = new OrderProcessor(order2);
// //         OrderProcessor processor3 = new OrderProcessor(order3);

// //         processor1.start();
// //         processor2.start();
// //         processor3.start();
// //     }
// // }




// // payment process n time of order placed
// import java.text.SimpleDateFormat;
// import java.util.Date;
// import java.util.Random;

// class Order {
//     private String orderID;
//     private String customerName;
//     private boolean paymentSuccessful;

//     public Order(String orderID, String customerName) {
//         this.orderID = orderID;
//         this.customerName = customerName;
//     }

//     public String getOrderID() {
//         return orderID;
//     }

//     public String getCustomerName() {
//         return customerName;
//     }

//     public boolean isPaymentSuccessful() {
//         return paymentSuccessful;
//     }

//     public void setPaymentSuccessful(boolean paymentSuccessful) {
//         this.paymentSuccessful = paymentSuccessful;
//     }
// }

// class OrderProcessor extends Thread {
//     private Order order;
//     private static final Random random = new Random();
//     private static final SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss"); // Time format

//     OrderProcessor(Order order) {
//         this.order = order;
//     }

//     private void log(String label, String message) {
//         System.out.println(formatter.format(new Date()) + " [" + label + "] " + message);
//     }

//     public void run() {
//         log("Order Placed", order.getCustomerName() + " placed an order (" + order.getOrderID() + ")");
        
//         // Simulating payment processing
//         log("Payment", "Processing payment for " + order.getCustomerName() + "...");
//         try {
//             Thread.sleep(2000);
//         } catch (InterruptedException e) {
//             System.out.println(e);
//         }

//         // Simulating payment success or failure
//         boolean paymentSuccess = random.nextBoolean();
//         order.setPaymentSuccessful(paymentSuccess);

//         if (!paymentSuccess) {
//             log("Payment Failed", order.getCustomerName() + "'s payment failed. Order (" + order.getOrderID() + ") canceled.");
//             return; // Stop processing if payment fails
//         }

//         log("Payment Success", "Payment successful for " + order.getCustomerName() + ". Order is now being processed...");

//         // Simulating order processing
//         log("Processing", "Processing order (" + order.getOrderID() + ") for " + order.getCustomerName());
//         try {
//             Thread.sleep(3000);
//         } catch (InterruptedException e) {
//             System.out.println(e);
//         }

//         log("Order Completed", order.getCustomerName() + "'s order (" + order.getOrderID() + ") has been successfully processed!");
//     }
// }

// public class ECommerceSystem {
//     public static void main(String[] args) {
//         Order order1 = new Order("ORD123", "Person 1");
//         Order order2 = new Order("ORD124", "Person 2");
//         Order order3 = new Order("ORD125", "Person 3");

//         OrderProcessor processor1 = new OrderProcessor(order1);
//         OrderProcessor processor2 = new OrderProcessor(order2);
//         OrderProcessor processor3 = new OrderProcessor(order3);

//         processor1.start();
//         processor2.start();
//         processor3.start();
//     }
// }



import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

class Order {
    private String orderID;
    private String customerName;
    private boolean paymentSuccessful;

    public Order(String orderID, String customerName) {
        this.orderID = orderID;
        this.customerName = customerName;
    }

    public String getOrderID() {
        return orderID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public boolean isPaymentSuccessful() {
        return paymentSuccessful;
    }

    public void setPaymentSuccessful(boolean paymentSuccessful) {
        this.paymentSuccessful = paymentSuccessful;
    }
}

class OrderProcessor extends Thread {
    private Order order;
    private static final Random random = new Random();
    private static final SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss"); // Time format

    OrderProcessor(Order order) {
        this.order = order;
    }

    private void log(String label, String message) {
        String output = formatter.format(new Date()) + " [" + label + "] " + message;
        System.out.printf("%-40s | %-40s | %-40s%n", 
                          order.getOrderID().equals("ORD123") ? output : "",
                          order.getOrderID().equals("ORD124") ? output : "",
                          order.getOrderID().equals("ORD125") ? output : "");
    }

    public void run() {
        log("Order Placed", order.getCustomerName() + " placed an order");

        // Simulating payment processing
        log("Payment", "Processing payment...");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        // Simulating payment success or failure
        boolean paymentSuccess = random.nextBoolean();
        order.setPaymentSuccessful(paymentSuccess);

        if (!paymentSuccess) {
            log("Payment Failed", "Payment failed. Order canceled.");
            return;
        }

        log("Payment Success", "Payment successful! Order is being processed...");

        // Simulating order processing
        log("Processing Order", "Order is being prepared...");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        log("Order Completed", "Order successfully completed!");
    }
}

public class ECommerceSystem {
    public static void main(String[] args) {
        Order order1 = new Order("ORD123", "Person 1");
        Order order2 = new Order("ORD124", "Person 2");
        Order order3 = new Order("ORD125", "Person 3");

        System.out.printf("%-40s | %-40s | %-40s%n", "Order 1 Processing Details", "Order 2 Processing Details", "Order 3 Processing Details");
        System.out.println("---------------------------------------------------------------------------------------------------------------");

        OrderProcessor processor1 = new OrderProcessor(order1);
        OrderProcessor processor2 = new OrderProcessor(order2);
        OrderProcessor processor3 = new OrderProcessor(order3);

        processor1.start();
        processor2.start();
        processor3.start();
    }
}
