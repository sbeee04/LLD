package Practice.LLD.Interface.PaymentProcessors;

import Practice.LLD.ENUM.PaymentMethod;
import Practice.LLD.Interface.Offer.Offer;
import Practice.LLD.Interface.Offer.UPIOffer;
import Practice.LLD.entity.Payment;

/**
 * UPI Payment Processor - Concrete Strategy
 * Implements PaymentMode for UPI payments
 * Follows: Single Responsibility Principle
 * Uses Composition for Offer functionality (Dependency Inversion Principle)
 */
public class UPIPaymentProcessor implements PaymentMode {

    private static final double MIN_AMOUNT = 1.0;
    private static final double MAX_AMOUNT = 100000.0;

    private final Offer offer;

    /**
     * Constructor with Offer dependency injection
     */
    public UPIPaymentProcessor(Offer offer) {
        this.offer = offer;
    }

    /**
     * Default constructor - uses UPIOffer by default
     */
    public UPIPaymentProcessor() {
        this.offer = new UPIOffer();
    }

    @Override
    public void validate(Payment payment) {
        if (payment == null || payment.getAmount() <= 0) {
            throw new UnsupportedOperationException("Validation Failed: Invalid payment amount");
        }

        if (payment.getAmount() < MIN_AMOUNT) {
            throw new UnsupportedOperationException("Validation Failed: Minimum UPI payment is Rs." + MIN_AMOUNT);
        }

        if (payment.getAmount() > MAX_AMOUNT) {
            throw new UnsupportedOperationException("Validation Failed: Maximum UPI payment is Rs." + MAX_AMOUNT);
        }

        System.out.println("UPI validation passed for amount: Rs." + payment.getAmount());
    }

    @Override
    public void processPayment(Payment payment) {
        System.out.println("Processing UPI Payment...");
        System.out.println("UPI ID: " + generateUPIId(payment.getUser().getName()));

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

        System.out.println("UPI payment processed successfully!");
        System.out.println("You saved Rs." + cashback + " with UPI offers!");
    }

    @Override
    public String getPaymentMethodName() {
        return PaymentMethod.UPI.name();
    }

    private String generateUPIId(String name) {
        String cleanName = name.toLowerCase().replaceAll("\\s+", "");
        return cleanName + "@paytm";
    }
}
