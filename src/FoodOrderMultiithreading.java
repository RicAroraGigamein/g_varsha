// Scenario:
// Scenario Description:
// A restaurant has three waiters (Waiter-1, Waiter-2, Waiter-3) who are actively taking and placing customer orders during service hours. Each waiter takes multiple orders (e.g., Pizza, Burger, Sushi, Pasta, Fries, etc.) and sends them to the kitchen, where a chef prepares each item one by one.

// Orders are served once they're prepared.
// The waiters continue placing more orders independently and simultaneously.
// After finishing their list of orders, each waiter announces they’re done.
// When all waiters are finished, the restaurant closes for the day.


import java.util.Random;

// Shared kitchen resource
class Kitchen {
    public synchronized void processOrder(String waiterName, String orderName) {
        System.out.println(waiterName + " placed order: " + orderName);

        try {
            int time = new Random().nextInt(3000) + 1000; // 1-4 seconds
            Thread.sleep(time); // Simulate cooking time
        } catch (InterruptedException e) {
            System.out.println("Order interrupted: " + orderName);
        }

        System.out.println("✅ Order ready: " + orderName + " (served by " + waiterName + ")");
    }
}

// Runnable waiter task
class Waiter implements Runnable {
    private String waiterName;
    private String[] orders;
    private Kitchen kitchen;

    public Waiter(String waiterName, String[] orders, Kitchen kitchen) {
        this.waiterName = waiterName;
        this.orders = orders;
        this.kitchen = kitchen;
    }

    @Override
    public void run() {
        for (String order : orders) {
            kitchen.processOrder(waiterName, order);
        }
        System.out.println("👨‍🍳 " + waiterName + " finished taking all orders.");
    }
}

// Main application
public class FoodOrderMultiithreading {
    public static void main(String[] args) {
        Kitchen kitchen = new Kitchen();

        // Waiters with different orders
        String[] orders1 = {"Pizza", "Pasta", "Salad"};
        String[] orders2 = {"Burger", "Fries", "Shake"};
        String[] orders3 = {"Sushi", "Ramen", "Mochi"};

        Thread waiter1 = new Thread(new Waiter("Waiter-1", orders1, kitchen));
        Thread waiter2 = new Thread(new Waiter("Waiter-2", orders2, kitchen));
        Thread waiter3 = new Thread(new Waiter("Waiter-3", orders3, kitchen));

        System.out.println("🚀 Restaurant started taking orders...\n");

        waiter1.start();
        waiter2.start();
        waiter3.start();

        try {
            waiter1.join();
            waiter2.join();
            waiter3.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("\n🎉 All orders have been processed. Restaurant is closing.");
    }
}
