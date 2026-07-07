package Practice.LLD.entity;

import Practice.LLD.ENUM.CardTransferType;
import Practice.LLD.ENUM.PaymentMethod;

import java.time.LocalDateTime;

/**
 * ScheduledPayment Entity
 * Represents a payment scheduled for future execution
 * Currently supports CARD payment method with IMPS/NEFT/RTGS transfer types
 */
public class ScheduledPayment {
    
    private static Long idCounter = 0L;
    
    private Long id;
    private User user;
    private PaymentMethod paymentMethod;
    private CardTransferType transferType;
    private double amount;
    private LocalDateTime scheduledTime;
    private ScheduleStatus status;
    private Long executedPaymentId;
    private String cardNumber;
    
    public ScheduledPayment(User user, PaymentMethod paymentMethod, CardTransferType transferType,
                           double amount, LocalDateTime scheduledTime, String cardNumber) {
        this.id = ++idCounter;
        this.user = user;
        this.paymentMethod = paymentMethod;
        this.transferType = transferType;
        this.amount = amount;
        this.scheduledTime = scheduledTime;
        this.status = ScheduleStatus.PENDING;
        this.executedPaymentId = null;
        this.cardNumber = cardNumber;
    }
    
    public enum ScheduleStatus {
        PENDING,
        EXECUTED,
        FAILED,
        CANCELLED
    }

    // Getters and Setters
    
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

    public CardTransferType getTransferType() {
        return transferType;
    }

    public void setTransferType(CardTransferType transferType) {
        this.transferType = transferType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(LocalDateTime scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public ScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleStatus status) {
        this.status = status;
    }

    public Long getExecutedPaymentId() {
        return executedPaymentId;
    }

    public void setExecutedPaymentId(Long executedPaymentId) {
        this.executedPaymentId = executedPaymentId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public String toString() {
        return "ScheduledPayment{" +
                "id=" + id +
                ", user=" + user.getName() +
                ", paymentMethod=" + paymentMethod +
                ", transferType=" + transferType +
                ", amount=" + amount +
                ", scheduledTime=" + scheduledTime +
                ", status=" + status +
                '}';
    }
}
