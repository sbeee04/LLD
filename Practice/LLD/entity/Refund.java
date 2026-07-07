package Practice.LLD.entity;

import Practice.LLD.ENUM.PaymentMethod;

public class Refund {

    private static Long idCounter = 0L;

    private Long id;
    private User user;
    private PaymentMethod originalPaymentMethod;
    private double refundAmount;
    private Payment originalPayment;

    public Refund(User user, PaymentMethod originalPaymentMethod, double refundAmount, Payment originalPayment) {
        this.id = ++idCounter;
        this.user = user;
        this.originalPaymentMethod = originalPaymentMethod;
        this.refundAmount = refundAmount;
        this.originalPayment = originalPayment;
    }

    public static Long getIdCounter() {
        return idCounter;
    }

    public static void setIdCounter(Long idCounter) {
        Refund.idCounter = idCounter;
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

    public PaymentMethod getOriginalPaymentMethod() {
        return originalPaymentMethod;
    }

    public void setOriginalPaymentMethod(PaymentMethod originalPaymentMethod) {
        this.originalPaymentMethod = originalPaymentMethod;
    }

    public double getRefundAmount() {
        return refundAmount;
    }

    public void setRefundAmount(double refundAmount) {
        this.refundAmount = refundAmount;
    }

    public Payment getOriginalPayment() {
        return originalPayment;
    }

    public void setOriginalPayment(Payment originalPayment) {
        this.originalPayment = originalPayment;
    }
}

