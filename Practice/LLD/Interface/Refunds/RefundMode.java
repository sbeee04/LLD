package Practice.LLD.Interface.Refunds;

import Practice.LLD.entity.Refund;

public interface RefundMode {

    void validate(Refund payment);

    void processRefund(Refund payment);

    String getRefundMethodName();

    String acknowledgeRefund(Refund payment);
}
