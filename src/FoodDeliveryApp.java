import java.util.ArrayList;

class FoodItem {
    String name;
    int quantity;
    double price;

    FoodItem(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    @Override
    public String toString() {
        return name + " x" + quantity + " = ₹" + (quantity * price);
    }
}

public class FoodDeliveryApp {
    public static void main(String[] args) {
        // Cart using ArrayList
        ArrayList<FoodItem> cart = new ArrayList<>();

        // 1. Add items to cart
        cart.add(new FoodItem("Pizza", 2, 250.0));
        cart.add(new FoodItem("Burger", 1, 120.0));
        cart.add(new FoodItem("Coke", 3, 50.0));

        // 2. Display cart
        System.out.println("🛒 Current Cart:");
        for (FoodItem item : cart) {
            System.out.println(item);
        }

        // 3. Update quantity of Burger (index 1)
        cart.get(1).quantity = 2;  // update directly
        System.out.println("\n✅ Updated Burger quantity to 2");

        // 4. Remove Coke from cart
        cart.remove(2); // removes item at index 2
        System.out.println("\n❌ Removed Coke from cart");

        // 5. Show updated cart
        System.out.println("\n🛒 Updated Cart:");
        for (FoodItem item : cart) {
            System.out.println(item);
        }

        // 6. Calculate total bill
        double total = 0;
        for (FoodItem item : cart) {
            total += item.quantity * item.price;
        }
        System.out.println("\n💰 Total Bill: ₹" + total);
    }
}
