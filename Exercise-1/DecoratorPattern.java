// Component
interface Pizza {
    String getDescription();
    double getCost();
}

// Concrete Component
class BasicPizza implements Pizza {
    public String getDescription() { return "Basic Pizza"; }
    public double getCost() { return 100; }
}

// Decorator
abstract class PizzaDecorator implements Pizza {
    protected Pizza pizza;
    public PizzaDecorator(Pizza pizza) { this.pizza = pizza; }
}

// Concrete Decorators
class Cheese extends PizzaDecorator {
    public Cheese(Pizza pizza) { super(pizza); }
    public String getDescription() { return pizza.getDescription() + ", Cheese"; }
    public double getCost() { return pizza.getCost() + 30; }
}
class Olives extends PizzaDecorator {
    public Olives(Pizza pizza) { super(pizza); }
    public String getDescription() { return pizza.getDescription() + ", Olives"; }
    public double getCost() { return pizza.getCost() + 20; }
}

// Test
public class DecoratorPattern {
    public static void main(String[] args) {
        Pizza pizza = new Cheese(new Olives(new BasicPizza()));
        System.out.println(pizza.getDescription() + " -> Cost: " + pizza.getCost());
    }
}
