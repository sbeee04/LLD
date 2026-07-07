package Practice.LLD.service;

import Practice.LLD.Interface.Refunds.CardRefundProcessor;
import Practice.LLD.Interface.Refunds.RefundMode;
import Practice.LLD.display.MenuDisplay;
import Practice.LLD.entity.Refund;
import Practice.LLD.factory.RefundProcessorFactory;

/**
 * RefundService - High-level service for refund operations
 *
 * Follows SOLID Principles:
 * - Single Responsibility: Orchestrates refund flow
 * - Open/Closed: Closed for modification, open for extension via new processors
 * - Dependency Inversion: Depends on RefundMode abstraction, not concrete classes
 *
 * Strategy Pattern Implementation:
 * - Uses RefundMode interface to delegate to specific refund implementations
 * - No switch/if-else statements based on payment type
 */
public class RefundService {

    private final RefundMode refundMode;
    private final Refund refund;

    /**
     * Constructor - Dependency Injection of RefundMode
     * @param refund Refund object containing user and refund details
     * @throws UnsupportedOperationException if refund not supported for payment method
     */
    public RefundService(Refund refund) {
        this.refund = refund;
        this.refundMode = RefundProcessorFactory.getRefundProcessor(refund.getOriginalPaymentMethod());
    }

    /**
     * Process the refund using Strategy Pattern
     * High-level method that delegates to the appropriate refund processor
     */
    public void processRefund() {
        processRefund(null);
    }

    public void processRefund(String cardNumber) {
        MenuDisplay.displayRefundInitiation(
            refund.getUser().getName(),
            refund.getOriginalPayment().getPaymentMethod().toString(),
            refund.getOriginalPayment().getAmount(),
            refund.getOriginalPayment().getId(),
            refundMode.getRefundMethodName(),
            refund.getRefundAmount()
        );

        System.out.println("Step 1: Validating refund...");
        refundMode.validate(refund);

        System.out.println("Step 2: Processing refund...");
        if (refundMode instanceof CardRefundProcessor && cardNumber != null) {
            ((CardRefundProcessor) refundMode).processRefund(refund, cardNumber);
        } else {
            refundMode.processRefund(refund);
        }

        System.out.println("=".repeat(60));
        System.out.println("REFUND SUCCESSFUL");
        System.out.println("=".repeat(60));
        System.out.println("Refund ID: " + refund.getId());
        if (refundMode instanceof CardRefundProcessor && cardNumber != null) {
            System.out.println(((CardRefundProcessor) refundMode).acknowledgeRefund(refund, cardNumber));
        } else {
            System.out.println(refundMode.acknowledgeRefund(refund));
        }
        System.out.println("=".repeat(60));
    }
}

