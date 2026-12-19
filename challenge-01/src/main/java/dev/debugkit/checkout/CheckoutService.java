package dev.debugkit.checkout;

import dev.debugkit.checkout.PaymentGateway.TestCard;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CheckoutService {
    private final OrderRepository orders;
    private final PaymentGateway payments;

    public CheckoutService(OrderRepository orders, PaymentGateway payments) {
        this.orders = orders;
        this.payments = payments;
    }

    public PurchaseOrder checkout(String item, TestCard card) {
        var order = new PurchaseOrder(item.strip());
        return saveAndAuthorize(order, card);
    }

    @Transactional
    public PurchaseOrder saveAndAuthorize(PurchaseOrder order, TestCard card) {
        var saved = orders.save(order);
        payments.authorize(saved.getId(), card);
        return saved;
    }
}
