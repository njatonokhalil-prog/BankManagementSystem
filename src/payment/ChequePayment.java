package payment;

public class ChequePayment implements Payment {
    private String chequeNumber;
    public ChequePayment(String chequeNumber) {
        this.chequeNumber = chequeNumber;
    }
    public void pay(double amount) {
        System.out.println("Payment of " + amount + " paid using cheque: " + chequeNumber);
    }
}