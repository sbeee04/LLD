package Practice.LLD.Interface.PaymentProcessors;

import Practice.LLD.ENUM.PaymentMethod;
import Practice.LLD.Interface.Offer.CardOffer;
import Practice.LLD.Interface.Offer.Offer;
import Practice.LLD.entity.Payment;

/**
 * Card Payment Processor - Concrete Strategy
 * Implements PaymentMode for Card payments
 * Follows: Single Responsibility Principle
 * Uses Composition for Offer functionality (Dependency Inversion Principle)
 */
public class CardPaymentProcessor implements PaymentMode{

    private static final double MIN_AMOUNT = 1.0;
    private static final double MAX_AMOUNT = 500000.0;

    private final Offer offer;
    /**
     * Default constructor - uses CardOffer by default
     */
    public CardPaymentProcessor() {
        this.offer = new CardOffer();
    }

    @Override
    public void validate(Payment payment) {
        if (payment == null || payment.getAmount() <= 0) {
            throw new UnsupportedOperationException("Validation Failed: Invalid payment amount");
        }

        if (payment.getAmount() < MIN_AMOUNT) {
            throw new UnsupportedOperationException("Validation Failed: Minimum card payment is Rs." + MIN_AMOUNT);
        }

        if (payment.getAmount() > MAX_AMOUNT) {
            throw new UnsupportedOperationException("Validation Failed: Maximum card payment is Rs." + MAX_AMOUNT);
        }

        System.out.println("Card validation passed for amount: Rs." + payment.getAmount());
    }

    @Override
    public void processPayment(Payment payment) {
        System.out.println("Processing Card Payment...");
        System.out.println("Card Number: **** **** **** " + generateMaskedCardNumber());

        double originalAmount = payment.getAmount();
        double cashback = offer.discountProcess(originalAmount);
        double finalAmount = originalAmount - cashback;

        System.out.println("Original Amount: Rs." + originalAmount);
        System.out.println("Cashback/Discount: Rs." + cashback);
        System.out.println("Final Amount to be charged: Rs." + finalAmount);

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Card payment processed successfully!");
        System.out.println("You saved Rs." + cashback + " with card offers!");
    }

    @Override
    public String getPaymentMethodName() {
        return PaymentMethod.CARD.name();
    }

    private String generateMaskedCardNumber() {
        return String.format("%04d", (int)(Math.random() * 10000));
    }
}
