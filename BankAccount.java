import java.util.Scanner;

public class BankAccount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();

        System.out.print("Enter deposit amount: ");
        double deposit = sc.nextDouble();

        System.out.print("Enter withdrawal amount: ");
        double withdrawal = sc.nextDouble();

        double finalBalance = balance + deposit - withdrawal;
        double available = balance + deposit;

        if (withdrawal > available) {
            System.out.println("Insufficient balance!");
        } else {
            System.out.println("Final Balance: ₹" + (available - withdrawal));
        }

        System.out.println("\nInitial Balance: ₹" + balance);
        System.out.println("Deposit: ₹" + deposit);
        System.out.println("Withdrawal: ₹" + withdrawal);
        System.out.println("Final Balance: ₹" + finalBalance);

        sc.close();
    }
}