// One file: PaymentStrategyExample.java

interface PaymentStrategy {
    void pay(double amount);
}

// Concrete strategies
class CreditCardPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card.");
    }
}

class PayPalPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using PayPal.");
    }
}

class UpiPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI.");
    }
}

// Context class
class ShoppingCart {
    private PaymentStrategy paymentStrategy;

    // Allows setting or changing strategy at runtime
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout(double amount) {
        if (paymentStrategy == null) {
            throw new IllegalStateException("Payment method not selected.");
        }
        paymentStrategy.pay(amount);
    }
}

public class PaymentStrategyExample {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        // User chooses Credit Card
        cart.setPaymentStrategy(new CreditCardPayment());
        cart.checkout(500.0);

        // User chooses PayPal
        cart.setPaymentStrategy(new PayPalPayment());
        cart.checkout(250.0);

        // User chooses UPI
        cart.setPaymentStrategy(new UpiPayment());
        cart.checkout(300.0);
    }
}
