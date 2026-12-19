package dev.debugkit.checkout;

import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {
    public enum TestCard { APPROVE, DECLINE }

    // Local simulation only. The gateway requires an assigned order ID.
    public void authorize(long orderId, TestCard card) {
        if (card == TestCard.DECLINE) {
            throw new PaymentDeclined(orderId);
        }
    }
}
