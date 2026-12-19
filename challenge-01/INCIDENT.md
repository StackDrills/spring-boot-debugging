# Incident 01 · A declined checkout appears in order history

**Source** · Customer support  
**Impact** · A customer may think a failed order will ship.  
**Your assignment** · Fix the checkout service and explain the evidence behind your change.

### Timeline from a clean run

| Time | Event | Observed |
| --- | --- | --- |
| 09:41:03 | Customer orders a mug | 201 Created, order 1 |
| 09:43:10 | Customer tries to buy a notebook | 402 Payment Required, order 2 |
| 09:43:16 | Customer checks order 2 | 200 OK, notebook visible |

Order IDs vary between runs. A declined response includes an ID for tracing. A lookup of that ID must return 404. Gaps in the ID sequence are fine.

### Acceptance criteria

- A valid approved checkout authorizes once and stores one order.
- A decline still returns 402 and its original error details. No rejected order remains in the database.
- Previously approved orders remain readable. Blank items fail before authorization.
- The payment simulator requires a database-generated order ID. Keep the save before authorization.
- Keep the controller contract, tests and simulator unchanged. Do not hide orders with a query filter or delete them after a decline.

### Reproduce

Run `sh mvnw test` from this directory. The [integration tests](src/test/java/dev/debugkit/checkout/CheckoutTest.java) exercise Spring MVC against a real H2 database. Start with the response to the second checkout and the subsequent GET.

**Optional manual check.** On macOS or Linux, to inspect the API with curl, use JDK 21 and run the following from this directory. Skipping tests lets you start the intentionally broken version. Always use the complete suite to judge your fix.

```sh
sh mvnw -DskipTests package
java -jar target/checkout-1.0.0.jar
```

In another terminal:

```sh
curl -i http://127.0.0.1:8080/checkout -H 'Content-Type: application/json' \
  -d '{"item":"Mug","testCard":"APPROVE"}'
curl -i http://127.0.0.1:8080/checkout -H 'Content-Type: application/json' \
  -d '{"item":"Notebook","testCard":"DECLINE"}'
# Replace 2 with the orderId from the declined response.
curl -i http://127.0.0.1:8080/orders/2
```

Stop the app with Ctrl+C. The tests use their own application context and do not need the server to be running.
