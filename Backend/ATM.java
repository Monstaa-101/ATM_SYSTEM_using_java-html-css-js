import java.io.*;
import java.util.*;

public class ATM {
    private static final String CORRECT_PIN = "1234";
    private static double balance = 1000.0;
    private static final String HISTORY_FILE = "history.txt";

    public static void main(String[] args) throws IOException {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter PIN: ");
            String inputPin = sc.nextLine();

            if (!inputPin.equals(CORRECT_PIN)) {
                System.out.println("Invalid PIN. Access denied.");
                return;
            }

            int option;
            do {
                System.out.println("\n=== ATM Menu ===");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transaction History");
                System.out.println("5. Exit");
                System.out.print("Choose an option: ");
                option = sc.nextInt();

                switch (option) {
                    case 1:
                        System.out.println(" Current Balance: ₹" + balance);
                        break;
                    case 2:
                        System.out.print("Enter amount to deposit: ");
                        double deposit = sc.nextDouble();
                        balance += deposit;
                        logTransaction("Deposited ₹" + deposit);
                        break;
                    case 3:
                        System.out.print("Enter amount to withdraw: ");
                        double withdraw = sc.nextDouble();
                        if (withdraw <= balance) {
                            balance -= withdraw;
                            logTransaction("Withdrew ₹" + withdraw);
                        } else {
                            System.out.println(" Insufficient funds.");
                        }
                        break;
                    case 4:
                        showTransactionHistory();
                        break;
                    case 5:
                        System.out.println(" Thank you for using the ATM!");
                        break;
                    default:
                        System.out.println("Invalid option!");
                }
            } while (option != 5);
        }
    }

    private static void logTransaction(String message) {
        try (FileWriter writer = new FileWriter(HISTORY_FILE, true)) {
            writer.write(new Date() + ": " + message + "\n");
        } catch (IOException e) {
            System.out.println(" Failed to log transaction.");
        }
    }

    private static void showTransactionHistory() {
        try (BufferedReader reader = new BufferedReader(new FileReader(HISTORY_FILE))) {
            String line;
            System.out.println(" Transaction History:");
            while ((line = reader.readLine()) != null) {
                System.out.println("  " + line);
            }
        } catch (IOException e) {
            System.out.println(" No transaction history found.");
        }
    }
}
