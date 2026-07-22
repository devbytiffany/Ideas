package BankAccount;
public class MainBank {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Tiffany", 1000);

        acc.deposit(500);

        try {
            acc.withdraw(2000); // more than balance — will throw exception
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction attempt finished.");
        }
    }
}