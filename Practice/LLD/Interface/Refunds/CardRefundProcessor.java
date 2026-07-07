package Practice.LLD.Interface.Refunds;

import Practice.LLD.ENUM.PaymentMethod;
import Practice.LLD.entity.Refund;

/**
 * Card Refund Processor - Concrete Strategy
 * Implements RefundMode for Card Refunds
 * Follows: Single Responsibility Principle
 */
public class CardRefundProcessor implements RefundMode {

    @Override
    public void validate(Refund refund) {
        if (refund == null || refund.getRefundAmount() <= 0) {
            throw new UnsupportedOperationException("Validation Failed: Invalid refund amount");
        }

        if (refund.getOriginalPayment() == null) {
            throw new UnsupportedOperationException("Validation Failed: Original payment not found");
        }

        if (refund.getRefundAmount() > refund.getOriginalPayment().getAmount()) {
            throw new UnsupportedOperationException(
                "Validation Failed: Refund amount Rs." + refund.getRefundAmount() +
                " exceeds original payment amount Rs." + refund.getOriginalPayment().getAmount()
            );
        }

        System.out.println("Card refund validation passed for amount: Rs." + refund.getRefundAmount());
    }

    @Override
    public void processRefund(Refund refund) {
        processRefund(refund, null);
    }

    public void processRefund(Refund refund, String cardNumber) {
        System.out.println("Processing Card Refund...");
        System.out.println("Card Number: " + maskCardNumber(cardNumber));
        System.out.println("Refund Amount: Rs." + refund.getRefundAmount());

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Card refund processed successfully!");
    }

    @Override
    public String getRefundMethodName() {
        return PaymentMethod.CARD.name();
    }

    @Override
    public String acknowledgeRefund(Refund refund) {
        return acknowledgeRefund(refund, null);
    }

    public String acknowledgeRefund(Refund refund, String cardNumber) {
        String maskedCard = maskCardNumber(cardNumber);
        return "Refund of Rs." + refund.getRefundAmount() +
               " initiated to Card " + maskedCard + ". " +
               "Refund ID: " + refund.getId() + ". " +
               "Please allow 2-3 business days for processing.";
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.isEmpty()) {
            return "****";
        }
        if (cardNumber.length() < 4) {
            return cardNumber;
        }
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}
