// Strategy
interface RouteStrategy {
    void buildRoute(String start, String end);
}

// Concrete Strategies
class FastestRoute implements RouteStrategy {
    public void buildRoute(String start, String end) {
        System.out.println("Fastest route from " + start + " to " + end);
    }
}
class CheapestRoute implements RouteStrategy {
    public void buildRoute(String start, String end) {
        System.out.println("Cheapest route (avoids tolls) from " + start + " to " + end);
    }
}
class ScenicRoute implements RouteStrategy {
    public void buildRoute(String start, String end) {
        System.out.println("Scenic route with sightseeing from " + start + " to " + end);
    }
}

// Context
class Navigator {
    private RouteStrategy strategy;
    public void setStrategy(RouteStrategy strategy) { this.strategy = strategy; }
    public void buildRoute(String start, String end) { strategy.buildRoute(start, end); }
}

// Test
public class StrategyPattern {
    public static void main(String[] args) {
        Navigator nav = new Navigator();
        nav.setStrategy(new FastestRoute());
        nav.buildRoute("City A", "City B");

        nav.setStrategy(new ScenicRoute());
        nav.buildRoute("City A", "City B");
    }
}
