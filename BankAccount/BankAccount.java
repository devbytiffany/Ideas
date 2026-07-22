package BankAccount;

public class BankAccount {
    String owner;
    double balance;

    BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds for " + owner);
        }
        balance -= amount;
        System.out.println(owner + " withdrew " + amount + ". New balance: " + balance);
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println(owner + " deposited " + amount + ". New balance: " + balance);
    }
}