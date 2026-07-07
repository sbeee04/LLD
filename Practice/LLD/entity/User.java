package Practice.LLD.entity;

import Practice.LLD.ENUM.PaymentMethod;

public class User {
    private String id;
    private String name;
    private PaymentMethod paymentMethod;

    public User(String id, String name, PaymentMethod paymentMethod) {
        this.id = id;
        this.name = name;
        this.paymentMethod = paymentMethod;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}
