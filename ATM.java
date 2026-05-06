import java.util.Scanner;

public class ATM {
    static double balance = 10000;

    static void checkBalance() {
        System.out.println("Balance: Rs." + balance);
    }

    static void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        balance += amount;
        System.out.println("Deposited Rs." + amount + " | New Balance: Rs." + balance);
    }

    static void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        if (amount > balance) throw new ArithmeticException("Insufficient funds.");
        balance -= amount;
        System.out.println("Withdrawn Rs." + amount + " | Remaining: Rs." + balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.Balance  2.Deposit  3.Withdraw  4.Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();
            try {
                if (ch == 1) checkBalance();
                else if (ch == 2) { System.out.print("Amount: "); deposit(sc.nextDouble()); }
                else if (ch == 3) { System.out.print("Amount: "); withdraw(sc.nextDouble()); }
                else { System.out.println("Goodbye!"); break; }
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            } finally {
                System.out.println("Transaction processed.");
            }
        }
    }
}