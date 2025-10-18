import java.util.Scanner;
import java.util.InputMismatchException;

public class Payment {
    private Subscription subscription;
    private double amount;
    private boolean isPaid; // Tracks if the payment has been completed
    private String paymentMethod; // Tracks the payment method (e.g., Credit Card, Cash)

    // Constructor
    public Payment(Subscription subscription) {
        if (subscription == null) {
            throw new IllegalArgumentException("Subscription cannot be null.");
        }
        this.subscription = subscription;
        this.amount = calculateAmount(subscription.getSubscriptionType());
        this.isPaid = false; // Initially, payment is not completed
    }

    // Getter for payment status
    public boolean isPaid() {
        return isPaid;
    }

    // Getter for amount
    public double getAmount() {
        return amount;
    }

    // Method to calculate amount based on subscription type
    private double calculateAmount(String subscriptionType) {
        switch (subscriptionType) {
            case "Basic":
                // Downcast to Basic and call getNewYearDiscount()
                return ((Basic) subscription).getNewYearDiscount();
            case "Standard":
                // Downcast to Standard and call getNewYearDiscount()
                return ((Standard) subscription).getNewYearDiscount();
            case "Premium":
                // Downcast to Premium and call getNewYearDiscount()
                return ((Premium) subscription).getNewYearDiscount();
            default:
                throw new IllegalArgumentException("Invalid subscription type: " + subscriptionType);
        }
    }


    // Method to process payment
    public void processPayment() {
        if (isPaid) {
            System.out.println("Payment has already been completed.");
            return; // Stop further execution
        }

        Scanner scanner = new Scanner(System.in);

        while (true) {
            try {
                // Asking user to choose the subscription type
                int subType = scanner.nextInt();

                // switch-case with numeric choices
                switch (subType) {
                    case 1:
                        subscription.setSubscriptionType("Basic");
                        break;
                    case 2:
                        subscription.setSubscriptionType("Standard");
                        break;
                    case 3:
                        subscription.setSubscriptionType("Premium");
                        break;
                    default:
                        System.out.println("Invalid option. Please select 1 for Basic, 2 for Standard, or 3 for Premium.");
                        continue;
                }
                break; // Exit loop once a valid option is selected
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number (1 for Basic, 2 for Standard, or 3 for Premium).");
                scanner.next(); // Clear the invalid input
            }
        }

        // Calculate the amount after selecting subscription
        amount = calculateAmount(String.valueOf(subscription.getSubscriptionType()));

        // Now asking for payment method
        while (true) {
            try {
                System.out.println("Choose a payment method (1 for Credit Card, 2 for Debit Card):");
                int method = scanner.nextInt();

                // Handle payment method
                switch (method) {
                    case 1:
                        paymentMethod = "Credit Card";
                        break;
                    case 2:
                        paymentMethod = "Debit Card";
                        break;
                    default:
                        System.out.println("Invalid option. Please select 1 for Credit Card or 2 for Debit Card.");
                        continue;
                }
                break; // Exit loop once a valid option is selected
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number (1 for Credit Card, 2 for Debit Card).");
                scanner.next(); // Clear the invalid input
            }
        }

        // Simulate payment process
        System.out.println("Processing payment of " + amount + " LE using " + paymentMethod + "...");
        isPaid = true;
        System.out.println("Payment successful!");
}
}
