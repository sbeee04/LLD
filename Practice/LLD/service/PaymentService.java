package Practice.LLD.service;

import Practice.LLD.Interface.PaymentProcessors.PaymentMode;
import Practice.LLD.display.MenuDisplay;
import Practice.LLD.entity.Payment;
import Practice.LLD.factory.PaymentProcessorFactory;

/**
 * PaymentService - High-level service for payment operations
 *
 * Follows SOLID Principles:
 * - Single Responsibility: Orchestrates payment flow
 * - Open/Closed: Closed for modification, open for extension via new processors
 * - Dependency Inversion: Depends on PaymentMode abstraction, not concrete classes
 *
 * Strategy Pattern Implementation:
 * - Uses PaymentMode interface to delegate to specific payment implementations
 * - No switch/if-else statements based on payment type
 */
public class PaymentService {

    private final PaymentMode paymentMode;
    private final Payment payment;

    /**
     * Constructor - Dependency Injection of PaymentMode
     * @param payment Payment object containing user and payment details
     */
    public PaymentService(Payment payment) {
        this.payment = payment;
        // Factory pattern: Get the appropriate processor based on payment method
        this.paymentMode = PaymentProcessorFactory.getProcessor(payment.getPaymentMethod());
    }

    /**
     * Process the payment using Strategy Pattern
     * High-level method that delegates to the appropriate payment processor
     */
    public void processPayment() {
        MenuDisplay.displayPaymentInitiation(
            payment.getUser().getName(),
            paymentMode.getPaymentMethodName(),
            payment.getAmount()
        );

        System.out.println("Validating payment...");
        paymentMode.validate(payment);

        System.out.println("Processing payment...");
        paymentMode.processPayment(payment);

        MenuDisplay.displayPaymentSuccess();
        System.out.println("Payment ID: " + payment.getId());
        System.out.println("Transaction completed for: " + payment.getUser().getName());
        System.out.println("=".repeat(60));
    }
}
