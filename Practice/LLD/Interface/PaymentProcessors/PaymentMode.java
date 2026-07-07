package Practice.LLD.Interface.PaymentProcessors;

import Practice.LLD.entity.Payment;


public interface PaymentMode {

    void validate(Payment payment);

    void processPayment(Payment payment);

    String getPaymentMethodName();
}
