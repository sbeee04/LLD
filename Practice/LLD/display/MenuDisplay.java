package Practice.LLD.display;

import Practice.LLD.entity.RefundDetails;
import Practice.LLD.entity.UserDetails;

import java.util.Scanner;

/**
 * MenuDisplay - Handles all UI/display logic
 * Follows Single Responsibility Principle - Only responsible for displaying menus and messages
 * Separates presentation logic from business logic
 */
public class MenuDisplay {

    public MenuDisplay() {}

    private static final String SEPARATOR = "=".repeat(50);
    private static final String LONG_SEPARATOR = "=".repeat(60);
    private static final String DASH_SEPARATOR = "-".repeat(60);

    /**
     * Display welcome message and action menu
     */
    public static void displayActionMenu(String userName) {
        System.out.println(SEPARATOR);
        System.out.println("Hi " + Character.toUpperCase(userName.charAt(0)) + userName.substring(1)+ " How can I help you?");
        System.out.println("1. Payment");
        System.out.println("2. Refund");
        System.out.println("3. Scheduled Payment");
        System.out.print("Enter your choice (1-3): ");
    }

    /**
     * Display payment method selection menu
     */
    public static void displayPaymentMenu() {
        System.out.println(SEPARATOR);
        System.out.println("Please proceed for payment.");
        System.out.println(SEPARATOR);
        System.out.println("Select payment method:");
        System.out.println("1. UPI");
        System.out.println("2. Wallet");
        System.out.println("3. Card");
        System.out.print("Enter your choice (1-3): ");
    }

    /**
     * Display refund payment method selection menu
     */
    public static void displayRefundPaymentMethodMenu() {
        System.out.println(SEPARATOR);
        System.out.println("Select payment method for refund:");
        System.out.println(SEPARATOR);
        System.out.println("1. UPI");
        System.out.println("2. Wallet");
        System.out.println("3. Card [AVAILABLE]");
        System.out.println(SEPARATOR);
        System.out.println("Note: Currently only CARD refunds are supported.");
        System.out.println("UPI and WALLET refunds may be available in future.");
        System.out.println(SEPARATOR);
        System.out.print("Enter your choice (1-3): ");
    }

    /**
     * Display refund request form and collect refund details
     */
    public static RefundDetails displayRefundMenu(Scanner scanner) {
        System.out.println(SEPARATOR);
        System.out.println("REFUND REQUEST");
        System.out.println(SEPARATOR);
        System.out.print("Enter your card number (16 digits): ");
        String cardNumber = scanner.next();
        System.out.print("Enter the refund amount: Rs.");
        double refundValue = scanner.nextDouble();
        return new RefundDetails(cardNumber, refundValue);
    }

    /**
     * Collect user details from input
     */
    public static UserDetails getUserDetails(Scanner scanner) {
        System.out.print("Enter User ID: ");
        String userId = scanner.next();
        System.out.print("Enter User Name: ");
        String userName = scanner.next();
        System.out.print("Enter Payment Amount: ");
        double amount = scanner.nextDouble();
        return new UserDetails(userId, userName, amount);
    }

    /**
     * Display invalid choice message
     */
    public static void displayInvalidChoice() {
        System.out.println("Invalid choice! Please enter 1, 2, or 3.");
    }

    /**
     * Display payment failure message
     */
    public static void displayPaymentFailure(String message) {
        System.out.println("Payment failed: " + message);
    }

    /**
     * Display refund failure message
     */
    public static void displayRefundFailure(String message) {
        System.out.println(LONG_SEPARATOR);
        System.out.println("REFUND FAILED");
        System.out.println(LONG_SEPARATOR);
        System.out.println("Error: " + message);
        System.out.println(LONG_SEPARATOR);
    }

    /**
     * Display unexpected error message
     */
    public static void displayUnexpectedError(String message) {
        System.out.println("Unexpected error: " + message);
    }

    /**
     * Display payment initiation header
     */
    public static void displayPaymentInitiation(String userName, String paymentMethod, double amount) {
        System.out.println(LONG_SEPARATOR);
        System.out.println("PAYMENT INITIATION");
        System.out.println(LONG_SEPARATOR);
        System.out.println("User: " + userName);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Amount: Rs." + amount);
        System.out.println(LONG_SEPARATOR);
    }

    /**
     * Display payment success message
     */
    public static void displayPaymentSuccess() {
        System.out.println(LONG_SEPARATOR);
        System.out.println("PAYMENT SUCCESSFUL");
        System.out.println(LONG_SEPARATOR);
    }

    /**
     * Display refund initiation with original payment details
     */
    public static void displayRefundInitiation(String userName, String originalPaymentMethod,
                                                double originalAmount, Long originalPaymentId,
                                                String requestedRefundMethod, double refundAmount) {
        System.out.println(LONG_SEPARATOR);
        System.out.println("REFUND INITIATION");
        System.out.println(LONG_SEPARATOR);
        System.out.println("User: " + userName);
        System.out.println(DASH_SEPARATOR);
        System.out.println("ORIGINAL PAYMENT DETAILS:");
        System.out.println("  Payment ID: " + originalPaymentId);
        System.out.println("  Payment Method: " + originalPaymentMethod);
        System.out.println("  Payment Amount: Rs." + originalAmount);
        System.out.println(DASH_SEPARATOR);
        System.out.println("REFUND REQUEST DETAILS:");
        System.out.println("  Requested Refund Method: " + requestedRefundMethod);
        System.out.println("  Requested Refund Amount: Rs." + refundAmount);
        System.out.println(LONG_SEPARATOR);
    }

    /**
     * Display scheduled payment menu (Card transfer type selection)
     */
    public static void displayScheduledPaymentTransferMenu() {
        System.out.println(SEPARATOR);
        System.out.println("Select Card Transfer Type:");
        System.out.println(SEPARATOR);
        System.out.println("1. IMPS (Immediate Payment - 24x7)");
        System.out.println("2. NEFT (Batch Processing - Hourly)");
        System.out.println("3. RTGS (Real-Time - High Value)");
        System.out.print("Enter choice (1-3): ");
    }

    /**
     * Display scheduled payment header
     */
    public static void displayScheduledPaymentHeader() {
        System.out.println(SEPARATOR);
        System.out.println("SCHEDULED CARD PAYMENT");
        System.out.println(SEPARATOR);
    }

    /**
     * Prompt for card number input
     */
    public static void promptCardNumber() {
        System.out.print("Enter Card Number (16 digits): ");
    }

    /**
     * Prompt for payment amount
     */
    public static void promptPaymentAmount() {
        System.out.print("Enter Payment Amount: Rs.");
    }

    /**
     * Prompt for schedule delay
     */
    public static void promptScheduleDelay() {
        System.out.print("Schedule payment after how many seconds? ");
    }

    /**
     * Display invalid transfer type choice message
     */
    public static void displayInvalidTransferTypeChoice() {
        System.out.println("Invalid choice, defaulting to IMPS");
    }

    /**
     * Display waiting for scheduled payment message
     */
    public static void displayWaitingForScheduledPayment(int pendingCount) {
        System.out.println("\nWaiting for scheduled payment execution...");
        System.out.println("Pending scheduled payments: " + pendingCount);
    }

    /**
     * Display pending scheduled payments count
     */
    public static void displayPendingScheduledPayments(int pendingCount) {
        System.out.println("\nPending scheduled payments: " + pendingCount);
    }
}
