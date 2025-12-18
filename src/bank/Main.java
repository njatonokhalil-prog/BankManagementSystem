package bank;
import payment.*;
public class Main {

    public static void main(String[] args) {
        Bank bank = new Bank();
        Account account = new Account("ACC007");
        account.deposit(1000);
        Payment cash = new CashPayment();
        Payment card = new CardPaymaent("686-375-638");
        Payment cheque = new ChequePayment("CHQ008");
        bank.processPayment(cash, 200);
        bank.processPayment(card, 300);
        bank.processPayment(cheque, 1000);
        System.out.println("Final balance: " + account.getBalance());
    }
}