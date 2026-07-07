package Practice.LLD.Interface.Offer;

/**
 * Wallet Offer - Concrete implementation of Offer
 * Provides 3% cashback on Wallet payments
 */
public class WalletOffer implements Offer {
    
    private static final double CASHBACK_PERCENTAGE = 0.03;
    
    @Override
    public double discountProcess(double amount) {
        return CASHBACK_PERCENTAGE * amount;
    }
}
