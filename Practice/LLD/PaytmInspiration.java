package Practice.LLD;

import Practice.LLD.ENUM.CardTransferType;
import Practice.LLD.ENUM.PaymentMethod;
import Practice.LLD.ENUM.UserAction;
import Practice.LLD.display.MenuDisplay;
import Practice.LLD.entity.*;
import Practice.LLD.service.PaymentService;
import Practice.LLD.service.RefundService;
import Practice.LLD.service.ScheduledPaymentService;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;

/**
 * Main application demonstrating SOLID principles
 * No switch/if-else statements - uses Map-based lookup
 */
public class PaytmInspiration {

    private static final Map<Integer, UserAction> userActions = new HashMap<>();
    private static final Map<Integer, PaymentMethod> userPaymentChoice = new HashMap<>();

    static{
        userActions.put(1, UserAction.PAYMENT);
        userActions.put(2, UserAction.REFUND);
        userActions.put(3, UserAction.SCHEDULED_PAYMENT);
    }

    static {
        userPaymentChoice.put(1, PaymentMethod.UPI);
        userPaymentChoice.put(2, PaymentMethod.WALLET);
        userPaymentChoice.put(3, PaymentMethod.CARD);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ScheduledPaymentService scheduledService = new ScheduledPaymentService();

        try {
            UserDetails userdetails = MenuDisplay.getUserDetails(scanner);
            validateUserDetails(userdetails);

            MenuDisplay.displayActionMenu(userdetails.userName());
            int userChoice = scanner.nextInt();
            UserAction userAction = userActions.get(userChoice);

            if (userAction == null) {
                MenuDisplay.displayInvalidChoice();
                return;
            }

            if (userAction.equals(UserAction.PAYMENT)) {
                MenuDisplay.displayPaymentMenu();
                int choice = scanner.nextInt();
                PaymentMethod method = getPaymentMethod(choice);
                if (method != null) {
                    processPayment(userdetails.userId(), userdetails.userName(), method, userdetails.amount());
                }
            } else if (userAction.equals(UserAction.REFUND)) {
                RefundDetails refundDetails = MenuDisplay.displayRefundMenu(scanner);
                MenuDisplay.displayRefundPaymentMethodMenu();
                int choice = scanner.nextInt();
                PaymentMethod method = getPaymentMethod(choice);
                if (method != null) {
                    refundPayment(userdetails.userId(), userdetails.userName(), method,
                                 refundDetails.amount(), refundDetails.cardNumber());
                }
            } else if (userAction.equals(UserAction.SCHEDULED_PAYMENT)) {
                processScheduledPayment(scanner, scheduledService, userdetails);
            }
        } finally {
            scanner.close();
            scheduledService.shutdown();
        }
    }

    private static PaymentMethod getPaymentMethod(int choice) {
        PaymentMethod method = userPaymentChoice.get(choice);
        if (method == null) {
            MenuDisplay.displayInvalidChoice();
        }
        return method;
    }

    private static void validateUserDetails(UserDetails userdetails) {
        if (Objects.isNull(userdetails)) {
            throw new IllegalArgumentException("user details cannot be null");
        }
        if(Objects.isNull(userdetails.userId()) || Objects.isNull(userdetails.userName())) {
            throw new IllegalArgumentException("user id and user name cannot be null");
        }
    }

    /**
     * Process payment using Strategy Pattern via Factory
     * No switch/if-else statements based on payment type
     * Follows Open/Closed Principle - can add new payment methods without modifying this code
     */
    private static void processPayment(String userId, String userName,
                                       PaymentMethod method, double amount) {
        try {
            User user = new User(userId, userName, method);
            Payment payment = new Payment(user, method, amount);

            PaymentService paymentService = new PaymentService(payment);
            paymentService.processPayment();

        } catch (UnsupportedOperationException e) {
            MenuDisplay.displayPaymentFailure(e.getMessage());
        } catch (Exception e) {
            MenuDisplay.displayUnexpectedError(e.getMessage());
        }
    }
    
    private static void refundPayment(String userId, String userName,
                                       PaymentMethod method, double amount, String cardNumber) {
        try {
            User user = new User(userId, userName, method);
            Payment originalPayment = new Payment(user, method, amount);
            Refund refund = new Refund(user, method, amount, originalPayment);

            RefundService refundService = new RefundService(refund);
            refundService.processRefund(cardNumber);

        } catch (UnsupportedOperationException e) {
            MenuDisplay.displayRefundFailure(e.getMessage());
        } catch (Exception e) {
            MenuDisplay.displayUnexpectedError(e.getMessage());
        }
    }

    /**
     * Process scheduled payment for Card (IMPS/NEFT/RTGS)
     * Demonstrates scheduling functionality following SOLID principles
     */
    private static void processScheduledPayment(Scanner scanner, ScheduledPaymentService scheduledService,
                                               UserDetails userdetails) {
        try {
            MenuDisplay.displayScheduledPaymentHeader();

            // Get card number
            MenuDisplay.promptCardNumber();
            String cardNumber = scanner.next();

            // Get amount
            MenuDisplay.promptPaymentAmount();
            double amount = scanner.nextDouble();

            // Select transfer type
            MenuDisplay.displayScheduledPaymentTransferMenu();
            int transferChoice = scanner.nextInt();

            CardTransferType transferType = switch (transferChoice) {
                case 1 -> CardTransferType.IMPS;
                case 2 -> CardTransferType.NEFT;
                case 3 -> CardTransferType.RTGS;
                default -> {
                    MenuDisplay.displayInvalidTransferTypeChoice();
                    yield CardTransferType.IMPS;
                }
            };

            // Get schedule time
            MenuDisplay.promptScheduleDelay();
            int delaySeconds = scanner.nextInt();

            LocalDateTime scheduledTime = LocalDateTime.now().plusSeconds(delaySeconds);

            // Create user and scheduled payment
            User user = new User(userdetails.userId(), userdetails.userName(), PaymentMethod.CARD);
            ScheduledPayment scheduledPayment = new ScheduledPayment(
                user,
                PaymentMethod.CARD,
                transferType,
                amount,
                scheduledTime,
                cardNumber
            );

            // Schedule the payment
            Long scheduleId = scheduledService.schedulePayment(scheduledPayment);

            MenuDisplay.displayWaitingForScheduledPayment(scheduledService.getPendingCount());

            // Wait for execution (in real app, this would run in background)
            Thread.sleep((delaySeconds + 2) * 1000L);

            MenuDisplay.displayPendingScheduledPayments(scheduledService.getPendingCount());

        } catch (UnsupportedOperationException e) {
            MenuDisplay.displayPaymentFailure(e.getMessage());
        } catch (Exception e) {
            MenuDisplay.displayUnexpectedError(e.getMessage());
        }
    }
}
