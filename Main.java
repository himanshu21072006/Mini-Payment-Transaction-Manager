
import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    private static PaymentManager paymentManager;

    private static PaymentMethod upiPayment;
    private static PaymentMethod cardPayment;

    public static void showMenu() {
        System.out.println("\n===== Payment Transaction Manager =====");
        System.out.println("1. Make a Payment");
        System.out.println("2. View Transaction History");
        System.out.println("3. Search Transaction");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void handlePayment() {

        try {
            System.out.print("Enter sender: ");
            String sender = sc.nextLine();

            System.out.print("Enter receiver: ");
            String receiver = sc.nextLine();

            System.out.print("Enter amount: ");
            BigDecimal amount = new BigDecimal(sc.nextLine());

            System.out.println("\nSelect Payment Method:");
            System.out.println("1. UPI");
            System.out.println("2. Card");
            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            PaymentMethod paymentMethod;

            if (choice == 1) {
                paymentMethod = upiPayment;
            } else if (choice == 2) {
                paymentMethod = cardPayment;
            } else {
                System.out.println("Invalid payment method!");
                return;
            }

            Transaction transaction = paymentManager.makePayment(
                    sender, receiver, amount, paymentMethod
            );

            System.out.println("\nPayment Result:");
            System.out.println(transaction);

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");

        } catch (InvalidPaymentDetailsException e) {
            System.out.println("Payment error: " + e.getMessage());

        } catch (PaymentStorageException e) {
            System.out.println("Storage error: " + e.getMessage());
        }
    }

    public static void showTransactionHistory() {

        System.out.println("\n===== Transaction History =====");

        java.util.List<Transaction> transactions =
                paymentManager.getTransactionHistory();

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    public static void searchTransaction() {

        System.out.print("Enter Transaction ID: ");
        String transactionId = sc.nextLine().trim();

        if (transactionId.isEmpty()) {
            System.out.println("Transaction ID cannot be empty.");
            return;
        }

        Transaction transaction =
                paymentManager.searchTransaction(transactionId);

        if (transaction != null) {
            System.out.println("\nTransaction Found:");
            System.out.println(transaction);
        } else {
            System.out.println("Transaction not found!");
        }
    }

    public static void main(String[] args) {

        try {
            TransactionRepository transactionRepository =
                    new FileTransactionRepository("transactions.dat");

            paymentManager = new PaymentManager(transactionRepository);

            BalanceRepository balanceRepository =
                    new FileBalanceRepository("balances.properties");

            upiPayment = new UpiPayment(
                    "himanshu@upi",
                    new BigDecimal("10000"),
                    balanceRepository
            );

            cardPayment = new CardPayment(
                    "1234567890123456",
                    "Himanshu Samriya",
                    new BigDecimal("10000"),
                    balanceRepository
            );

            boolean running = true;

            while (running) {

                showMenu();

                try {
                    int choice = Integer.parseInt(sc.nextLine());

                    switch (choice) {

                        case 1:
                            handlePayment();
                            break;

                        case 2:
                            showTransactionHistory();
                            break;

                        case 3:
                            searchTransaction();
                            break;

                        case 4:
                            running = false;
                            System.out.println(
                                    "Thank you for using Payment Transaction Manager!"
                            );
                            break;

                        default:
                            System.out.println("Invalid choice! Try again.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println(
                            "Please enter a valid menu option."
                    );

                } catch (PaymentStorageException e) {
                    System.out.println(
                            "Storage error: " + e.getMessage()
                    );
                }
            }

        } catch (InvalidPaymentDetailsException e) {
            System.out.println(
                    "Initialization error: " + e.getMessage()
            );

        } catch (PaymentStorageException e) {
            System.out.println(
                    "Storage initialization error: " + e.getMessage()
            );

        } finally {
            sc.close();
        }
    }
}
