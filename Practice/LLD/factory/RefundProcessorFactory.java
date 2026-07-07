package Practice.LLD.factory;

import Practice.LLD.ENUM.PaymentMethod;
import Practice.LLD.Interface.Refunds.CardRefundProcessor;
import Practice.LLD.Interface.Refunds.RefundMode;

import java.util.HashMap;
import java.util.Map;

/**
 * Factory Pattern for Refund Processors
 *
 * Follows SOLID Principles:
 * - Open/Closed: Can add new refund processors without modifying existing code
 * - Dependency Inversion: Returns RefundMode interface, not concrete classes
 * - Single Responsibility: Only responsible for creating refund processors
 *
 * Benefits:
 * - No switch/if-else statements
 * - Centralized object creation
 * - Easy to extend with new refund methods
 */
public class RefundProcessorFactory {

    private static final Map<PaymentMethod, RefundMode> refundProcessors = new HashMap<>();

    static {
        refundProcessors.put(PaymentMethod.CARD, new CardRefundProcessor());
    }

    /**
     * Gets the appropriate refund processor for the given payment method
     *
     * @param paymentMethod The original payment method
     * @return RefundMode instance
     * @throws UnsupportedOperationException if refund is not supported for this payment method
     */
    public static RefundMode getRefundProcessor(PaymentMethod paymentMethod) {
        RefundMode processor = refundProcessors.get(paymentMethod);

        if (processor == null) {
            throw new UnsupportedOperationException(
                "Refund not supported for " + paymentMethod + " payment method. " +
                "Currently, only CARD refunds are available. " +
                "UPI and WALLET refunds may be adopted in the future."
            );
        }

        return processor;
    }

    public static boolean supportsRefund(PaymentMethod paymentMethod) {
        return refundProcessors.containsKey(paymentMethod);
    }

    public static void registerRefundProcessor(PaymentMethod paymentMethod, RefundMode processor) {
        refundProcessors.put(paymentMethod, processor);
        System.out.println("New refund processor registered: " + paymentMethod);
    }
}

