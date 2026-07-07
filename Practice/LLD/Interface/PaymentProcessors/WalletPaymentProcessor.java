package Practice.LLD.Interface.PaymentProcessors;

import Practice.LLD.ENUM.PaymentMethod;
import Practice.LLD.Interface.Offer.Offer;
import Practice.LLD.Interface.Offer.WalletOffer;
import Practice.LLD.entity.Payment;

/**
 * Wallet Payment Processor - Concrete Strategy
 * Implements PaymentMode for Wallet payments (PayTM, PhonePe, etc.)
 * Follows: Single Responsibility Principle
 * Uses Composition for Offer functionality (Dependency Inversion Principle)
 */
public class WalletPaymentProcessor implements PaymentMode {

    private static final double MIN_AMOUNT = 1.0;
    private static final double MAX_AMOUNT = 200000.0;
    private static final double WALLET_BALANCE = 50000.0; // Simulated balance

    private final Offer offer;

    /**
     * Constructor with Offer dependency injection
     */
    public WalletPaymentProcessor(Offer offer) {
        this.offer = offer;
    }

    /**
     * Default constructor - uses WalletOffer by default
     */
    public WalletPaymentProcessor() {
        this.offer = new WalletOffer();
    }

    @Override
    public void validate(Payment payment) {
        if (payment == null || payment.getAmount() <= 0) {
            throw new UnsupportedOperationException("Validation Failed: Invalid payment amount");
        }

        if (payment.getAmount() < MIN_AMOUNT) {
            throw new UnsupportedOperationException("Validation Failed: Minimum wallet payment is Rs." + MIN_AMOUNT);
        }

        if (payment.getAmount() > MAX_AMOUNT) {
            throw new UnsupportedOperationException("Validation Failed: Maximum wallet payment is Rs." + MAX_AMOUNT);
        }

        if (payment.getAmount() > WALLET_BALANCE) {
            throw new UnsupportedOperationException("Validation Failed: Insufficient wallet balance. Available: Rs." + WALLET_BALANCE);
        }

        System.out.println("Wallet validation passed for amount: Rs." + payment.getAmount());
        System.out.println("Wallet Balance: Rs." + WALLET_BALANCE);
    }

    @Override
    public void processPayment(Payment payment) {
        System.out.println("Processing Wallet Payment...");
        System.out.println("Wallet Provider: PayTM Wallet");

        double originalAmount = payment.getAmount();
        double cashback = offer.discountProcess(originalAmount);
        double finalAmount = originalAmount - cashback;

        System.out.println("Original Amount: Rs." + originalAmount);
        System.out.println("Cashback/Discount: Rs." + cashback);
        System.out.println("Final Amount to be charged: Rs." + finalAmount);
        System.out.println("Remaining Balance: Rs." + (WALLET_BALANCE - finalAmount));

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Wallet payment processed successfully!");
        System.out.println("You saved Rs." + cashback + " with wallet offers!");
    }

    @Override
    public String getPaymentMethodName() {
        return PaymentMethod.WALLET.name();
    }
}
