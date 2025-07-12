// One file: CoffeeDecoratorExample.java

interface Coffee {
    String getDescription();
    double getCost();
}

// Base Coffee
class BasicCoffee implements Coffee {
    public String getDescription() {
        return "Basic Coffee";
    }

    public double getCost() {
        return 5.0;
    }
}

// Abstract Decorator
abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    public String getDescription() {
        return coffee.getDescription();
    }

    public double getCost() {
        return coffee.getCost();
    }
}

// Concrete Decorators
class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    public String getDescription() {
        return coffee.getDescription() + ", Milk";
    }

    public double getCost() {
        return coffee.getCost() + 1.5;
    }
}

class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    public String getDescription() {
        return coffee.getDescription() + ", Sugar";
    }

    public double getCost() {
        return coffee.getCost() + 0.5;
    }
}

class WhipDecorator extends CoffeeDecorator {
    public WhipDecorator(Coffee coffee) {
        super(coffee);
    }

    public String getDescription() {
        return coffee.getDescription() + ", Whipped Cream";
    }

    public double getCost() {
        return coffee.getCost() + 2.0;
    }
}

public class CoffeeDecoratorExample {
    public static void main(String[] args) {
        // Start with basic coffee
        Coffee myCoffee = new BasicCoffee();

        // Add milk
        myCoffee = new MilkDecorator(myCoffee);

        // Add sugar
        myCoffee = new SugarDecorator(myCoffee);

        // Add whipped cream
        myCoffee = new WhipDecorator(myCoffee);

        System.out.println("Order: " + myCoffee.getDescription());
        System.out.println("Total Cost: ₹" + myCoffee.getCost());
    }
}
