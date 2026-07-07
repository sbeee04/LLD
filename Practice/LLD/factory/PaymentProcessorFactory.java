package Practice.LLD.factory;

import Practice.LLD.ENUM.PaymentMethod;
import Practice.LLD.Interface.PaymentProcessors.CardPaymentProcessor;
import Practice.LLD.Interface.PaymentProcessors.PaymentMode;
import Practice.LLD.Interface.PaymentProcessors.UPIPaymentProcessor;
import Practice.LLD.Interface.PaymentProcessors.WalletPaymentProcessor;

import java.util.HashMap;
import java.util.Map;

/**
 * Factory Pattern for Payment Processors
 * 
 * Follows SOLID Principles:
 * - Open/Closed: Can add new payment processors without modifying existing code
 * - Dependency Inversion: Returns PaymentMode interface, not concrete classes
 * - Single Responsibility: Only responsible for creating payment processors
 * 
 * Benefits:
 * - No switch/if-else statements
 * - Centralized object creation
 * - Easy to extend with new payment methods
 */
public class PaymentProcessorFactory {
    
    // Strategy: Store processors in a map for easy lookup
    private static final Map<PaymentMethod, PaymentMode> processors = new HashMap<>();
    
    // Static initialization block - registers all processors
    static {
        processors.put(PaymentMethod.CARD, new CardPaymentProcessor());
        processors.put(PaymentMethod.UPI, new UPIPaymentProcessor());
        processors.put(PaymentMethod.WALLET, new WalletPaymentProcessor());
    }
    
    /**
     * Gets the appropriate payment processor for the given payment method
     * 
     * @param paymentMethod The payment method
     * @return PaymentMode instance
     * @throws IllegalArgumentException if payment method is not supported
     */
    public static PaymentMode getProcessor(PaymentMethod paymentMethod) {
        PaymentMode processor = processors.get(paymentMethod);
        
        if (processor == null) {
            throw new IllegalArgumentException(
                "Unsupported payment method: " + paymentMethod + 
                ". Please add processor in PaymentProcessorFactory."
            );
        }
        
        return processor;
    }
    
    /**
     * Register a new payment processor (for extensibility)
     * Allows adding new payment methods at runtime without modifying factory code
     *
     * @param paymentMethod Payment method enum
     * @param processor Payment processor implementation
     */
    public static void registerProcessor(PaymentMethod paymentMethod, PaymentMode processor) {
        processors.put(paymentMethod, processor);
        System.out.println("New payment processor registered: " + paymentMethod);
    }
    
    /**
     * Check if a payment method is supported
     * 
     * @param paymentMethod Payment method to check
     * @return true if supported, false otherwise
     */
    public static boolean isSupported(PaymentMethod paymentMethod) {
        return processors.containsKey(paymentMethod);
    }
}
