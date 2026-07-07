package Practice.LLD.Interface.Offer;

/**
 * Card Offer - Concrete implementation of Offer
 * Provides 10% cashback on Card payments
 */
public class CardOffer implements Offer {

    private static final double CASHBACK_PERCENTAGE = 0.10;

    @Override
    public double discountProcess(double amount) {
        return CASHBACK_PERCENTAGE * amount;
    }
}
