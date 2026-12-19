package dev.debugkit.checkout;

public class PaymentDeclined extends RuntimeException {
    private final long orderId;

    public PaymentDeclined(long orderId) {
        super("Payment declined");
        this.orderId = orderId;
    }

    public long orderId() {
        return orderId;
    }
}
