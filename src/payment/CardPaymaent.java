package payment;

public class CardPaymaent implements Payment {
    private String cardNumber;
    public CardPaymaent(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    public void pay(double amount) {
        System.out.println("Payment of " + amount + " paid using card: " + cardNumber);
    }
}
