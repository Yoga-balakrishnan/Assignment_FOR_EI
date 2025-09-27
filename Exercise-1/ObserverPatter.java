import java.util.List;
import java.util.ArrayList;

// Subject
interface Stock {
    void addObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers(double price);
}

// Concrete Subject
class StockMarket implements Stock {
    private List<Observer> observers = new ArrayList<>();
    private double price;

    public void setPrice(double price) {
        this.price = price;
        notifyObservers(price);
    }

    public void addObserver(Observer o) { observers.add(o); }
    public void removeObserver(Observer o) { observers.remove(o); }
    public void notifyObservers(double price) {
        for (Observer o : observers) o.update(price);
    }
}

// Observer
interface Observer {
    void update(double price);
}

// Concrete Observers
class MobileApp implements Observer {
    public void update(double price) { System.out.println("Mobile App: New stock price = " + price); }
}
class EmailAlert implements Observer {
    public void update(double price) { System.out.println("Email Alert: Stock price changed to " + price); }
}

// Test
public class ObserverPatter {
    public static void main(String[] args) {
        StockMarket market = new StockMarket();
        market.addObserver(new MobileApp());
        market.addObserver(new EmailAlert());

        market.setPrice(150.0);
        market.setPrice(200.5);
    }
}
