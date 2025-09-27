// Target
interface PaymentProcessor {
    void pay(int amount);
}

// Adaptee (old system)
class OldBankAPI {
    void makePayment(int money) {
        System.out.println("Payment of " + money + " processed via OldBankAPI");
    }
}

// Adapter
class OldBankAdapter implements PaymentProcessor {
    private OldBankAPI oldBank = new OldBankAPI();
    public void pay(int amount) {
        oldBank.makePayment(amount);
    }
}

// New System
class NewBankAPI implements PaymentProcessor {
    public void pay(int amount) {
        System.out.println("Payment of " + amount + " processed via NewBankAPI");
    }
}

// Test
public class AdapterPattern {
    public static void main(String[] args) {
        PaymentProcessor p1 = new OldBankAdapter();
        PaymentProcessor p2 = new NewBankAPI();

        p1.pay(500);
        p2.pay(1200);
    }
}
