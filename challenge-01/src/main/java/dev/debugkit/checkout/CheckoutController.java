package dev.debugkit.checkout;

import dev.debugkit.checkout.PaymentGateway.TestCard;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class CheckoutController {
    record Request(String item, TestCard testCard) {}
    record Decline(String error, long orderId) {}

    private final CheckoutService checkout;
    private final OrderRepository orders;

    public CheckoutController(CheckoutService checkout, OrderRepository orders) {
        this.checkout = checkout;
        this.orders = orders;
    }

    @PostMapping("/checkout")
    @ResponseStatus(HttpStatus.CREATED)
    public PurchaseOrder create(@RequestBody Request request) {
        if (request.item() == null || request.item().isBlank() || request.testCard() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        return checkout.checkout(request.item(), request.testCard());
    }

    @GetMapping("/orders/{id}")
    public ResponseEntity<PurchaseOrder> find(@PathVariable long id) {
        return ResponseEntity.of(orders.findById(id));
    }

    @ExceptionHandler(PaymentDeclined.class)
    @ResponseStatus(HttpStatus.PAYMENT_REQUIRED)
    public Decline declined(PaymentDeclined failure) {
        return new Decline(failure.getMessage(), failure.orderId());
    }
}
