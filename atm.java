import java.util.Scanner;
class Practice {
    public static void main(String args[]) {
        final int ATM_PIN = 1234; // Defined ATM PIN
        double balance = 50000.0;  // Initial balance

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter ATM PIN: ");
        int enteredPin = scan.nextInt();

        if (enteredPin == ATM_PIN) {
            System.out.println("PIN correct.");
            System.out.println("Choose an option:");
            System.out.println("1. Withdraw Amount");
            System.out.println("2. Check Balance");
            int choice = scan.nextInt();

            if (choice == 1) {
                System.out.print("Enter amount to withdraw: ");
                double amount = scan.nextDouble();

                if (amount <= balance) {
                    balance -= amount;
                    System.out.println("Transaction complete.");
                    System.out.println("Remaining balance: " + balance);
                } else {
                    System.out.println("Insufficient balance.");
                }
            } else if (choice == 2) {
                System.out.println("Current balance: " + balance);
            } else {
                System.out.println("Invalid option.");
            }
        } else {
            System.out.println("Incorrect PIN.");
        }
    }
}
