package Practice.LLD.Interface.Offer;

/**
 * UPI Offer - Concrete implementation of Offer
 * Provides 5% cashback on UPI payments
 */
public class UPIOffer implements Offer {
    
    private static final double CASHBACK_PERCENTAGE = 0.05;
    
    @Override
    public double discountProcess(double amount) {
        return CASHBACK_PERCENTAGE * amount;
    }
}
