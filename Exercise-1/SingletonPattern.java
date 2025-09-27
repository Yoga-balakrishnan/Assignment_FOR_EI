class Scoreboard {
    private static Scoreboard instance;
    private int score;

    private Scoreboard() {}

    public static Scoreboard getInstance() {
        if (instance == null) instance = new Scoreboard();
        return instance;
    }

    public void addScore(int points) {
        score += points;
        System.out.println("Updated Score: " + score);
    }
}

// Test
public class SingletonPattern {
    public static void main(String[] args) {
        Scoreboard s1 = Scoreboard.getInstance();
        Scoreboard s2 = Scoreboard.getInstance();

        s1.addScore(10);
        s2.addScore(20); // same instance
    }
}
