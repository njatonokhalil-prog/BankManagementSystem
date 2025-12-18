package bank;
import payment.Payment;
public class Bank {
    public void processPayment(Payment payment, double amount) {
        payment.pay(amount);
    }
}
