package Practice.LLD.service;

import Practice.LLD.ENUM.CardTransferType;
import Practice.LLD.entity.Payment;
import Practice.LLD.entity.ScheduledPayment;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.concurrent.*;

/**
 * ScheduledPaymentService - Manages scheduled payments
 * 
 * Follows SOLID Principles:
 * - Single Responsibility: Only handles scheduling logic
 * - Open/Closed: Can extend to support new payment methods
 * - Dependency Inversion: Uses PaymentService abstraction
 * 
 * Uses Java ScheduledExecutorService for time-based execution
 */
public class ScheduledPaymentService {
    
    private final ScheduledExecutorService scheduler;
    private final ConcurrentHashMap<Long, ScheduledFuture<?>> scheduledTasks;
    
    public ScheduledPaymentService() {
        this.scheduler = Executors.newScheduledThreadPool(3);
        this.scheduledTasks = new ConcurrentHashMap<>();
    }
    

    public Long schedulePayment(ScheduledPayment scheduledPayment) {
        validateScheduledPayment(scheduledPayment);
        
        long delayInSeconds = calculateDelay(scheduledPayment.getScheduledTime());
        
        if (delayInSeconds < 0) {
            throw new IllegalArgumentException("Scheduled time must be in the future");
        }
        
        System.out.println("=".repeat(60));
        System.out.println("PAYMENT SCHEDULED SUCCESSFULLY");
        System.out.println("=".repeat(60));
        System.out.println("Schedule ID: " + scheduledPayment.getId());
        System.out.println("User: " + scheduledPayment.getUser().getName());
        System.out.println("Amount: Rs." + scheduledPayment.getAmount());
        System.out.println("Payment Method: " + scheduledPayment.getPaymentMethod());
        System.out.println("Transfer Type: " + getTransferTypeDescription(scheduledPayment.getTransferType()));
        System.out.println("Scheduled Time: " + scheduledPayment.getScheduledTime());
        System.out.println("Delay: " + formatDelay(delayInSeconds));
        System.out.println("=".repeat(60));
        
        // Schedule the task
        ScheduledFuture<?> future = scheduler.schedule(
            () -> executeScheduledPayment(scheduledPayment),
            delayInSeconds,
            TimeUnit.SECONDS
        );
        
        scheduledTasks.put(scheduledPayment.getId(), future);
        
        return scheduledPayment.getId();
    }
    
    /**
     * Cancel a scheduled payment
     * @param scheduleId Schedule ID to cancel
     * @return true if cancelled successfully
     */
    public boolean cancelScheduledPayment(Long scheduleId) {
        ScheduledFuture<?> future = scheduledTasks.get(scheduleId);
        
        if (future == null) {
            System.out.println("Schedule ID " + scheduleId + " not found");
            return false;
        }
        
        boolean cancelled = future.cancel(false);
        
        if (cancelled) {
            scheduledTasks.remove(scheduleId);
            System.out.println("=".repeat(60));
            System.out.println("SCHEDULED PAYMENT CANCELLED");
            System.out.println("Schedule ID: " + scheduleId);
            System.out.println("=".repeat(60));
        }
        
        return cancelled;
    }
    
    /**
     * Execute the scheduled payment
     */
    private void executeScheduledPayment(ScheduledPayment scheduledPayment) {
        try {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("EXECUTING SCHEDULED PAYMENT");
            System.out.println("=".repeat(60));
            System.out.println("Schedule ID: " + scheduledPayment.getId());
            System.out.println("Executing at: " + LocalDateTime.now());
            System.out.println("=".repeat(60));
            
            // Create actual payment
            Payment payment = new Payment(
                scheduledPayment.getUser(),
                scheduledPayment.getPaymentMethod(),
                scheduledPayment.getAmount()
            );
            
            // Process payment
            PaymentService paymentService = new PaymentService(payment);
            paymentService.processPayment();
            
            // Update scheduled payment status
            scheduledPayment.setStatus(ScheduledPayment.ScheduleStatus.EXECUTED);
            scheduledPayment.setExecutedPaymentId(payment.getId());
            
            scheduledTasks.remove(scheduledPayment.getId());
            
            System.out.println("=".repeat(60));
            System.out.println("SCHEDULED PAYMENT COMPLETED");
            System.out.println("Payment ID: " + payment.getId());
            System.out.println("Schedule ID: " + scheduledPayment.getId());
            System.out.println("=".repeat(60));
            
        } catch (Exception e) {
            scheduledPayment.setStatus(ScheduledPayment.ScheduleStatus.FAILED);
            System.err.println("Scheduled payment execution failed: " + e.getMessage());
        }
    }
    
    private void validateScheduledPayment(ScheduledPayment scheduledPayment) {
        if (scheduledPayment == null) {
            throw new IllegalArgumentException("Scheduled payment cannot be null");
        }
        if (scheduledPayment.getAmount() <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than 0");
        }
        if (scheduledPayment.getScheduledTime() == null) {
            throw new IllegalArgumentException("Scheduled time cannot be null");
        }
    }

    private long calculateDelay(LocalDateTime scheduledTime) {
        LocalDateTime now = LocalDateTime.now();
        Duration duration = Duration.between(now, scheduledTime);
        return duration.getSeconds();
    }

    private String formatDelay(long delayInSeconds) {
        long hours = delayInSeconds / 3600;
        long minutes = (delayInSeconds % 3600) / 60;
        long seconds = delayInSeconds % 60;

        if (hours > 0) {
            return String.format("%d hours, %d minutes, %d seconds", hours, minutes, seconds);
        } else if (minutes > 0) {
            return String.format("%d minutes, %d seconds", minutes, seconds);
        } else {
            return String.format("%d seconds", seconds);
        }
    }

    private String getTransferTypeDescription(CardTransferType transferType) {
        return switch (transferType) {
            case IMPS -> "IMPS (Immediate Payment - 24x7)";
            case NEFT -> "NEFT (Batch Processing - Hourly Settlement)";
            case RTGS -> "RTGS (Real-Time - High Value)";
        };
    }

    /**
     * Shutdown the scheduler gracefully
     */
    public void shutdown() {
        System.out.println("Shutting down scheduled payment service...");
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(60, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Get count of pending scheduled payments
     */
    public int getPendingCount() {
        return scheduledTasks.size();
    }
}
