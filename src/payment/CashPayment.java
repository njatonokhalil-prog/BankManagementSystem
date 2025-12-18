package payment;

public class CashPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Payment of " + amount + " paid in cash. ");
    }
}