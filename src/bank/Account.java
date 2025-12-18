package bank;

public class Account {
    private String accountNumber;
    private double balance;
    public Account(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0;
    }
    public void deposit(double amount) {
        balance += amount;
    }
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance. ");
        }
    }
    public double getBalance() {
        return balance;
    }
}
