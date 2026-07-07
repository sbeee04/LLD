package Practice.LLD.entity;

import Practice.LLD.ENUM.PaymentMethod;

public class Payment {

    private static Long idCounter = 0L;

    private Long id;
    private User user;
    private PaymentMethod paymentMethod;
    private double amount;
    private boolean isRefunded;
    private Long refundId;

    public Payment(User user, PaymentMethod paymentMethod, double amount) {
        this.id = ++idCounter;
        this.user = user;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.isRefunded = false;
        this.refundId = null;
    }

    public static Long getIdCounter() {
        return idCounter;
    }

    public static void setIdCounter(Long idCounter) {
        Payment.idCounter = idCounter;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean isRefunded() {
        return isRefunded;
    }

    public void setRefunded(boolean refunded) {
        isRefunded = refunded;
    }

    public Long getRefundId() {
        return refundId;
    }

    public void setRefundId(Long refundId) {
        this.refundId = refundId;
    }
}
