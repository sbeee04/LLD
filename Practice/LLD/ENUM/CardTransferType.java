package Practice.LLD.ENUM;

/**
 * Card Transfer Types for Scheduled Payments
 * IMPS - Immediate Payment Service (24x7, instant)
 * NEFT - National Electronic Funds Transfer (hourly batches)
 * RTGS - Real Time Gross Settlement (high value, real-time)
 */
public enum CardTransferType {
    IMPS,   // Immediate - 24x7 instant transfer
    NEFT,   // Batch processing - hourly settlement
    RTGS    // Real-time - for high value transactions
}
