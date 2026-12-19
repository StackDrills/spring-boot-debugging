# Hints · Open one at a time

<details>
<summary>1 · Which layer is responsible?</summary>

The test makes a fresh request after the decline. Set a breakpoint in the GET handler. Where does the response body come from? Does this rule out a browser cache?

</details>

<details>
<summary>2 · What has already happened when the card is declined?</summary>

Pause immediately after the save and before authorization. A generated ID tells you that an insert occurred. How could you tell whether the insert can still be rolled back? Evaluate `org.springframework.transaction.support.TransactionSynchronizationManager.isActualTransactionActive()` there.

</details>

<details>
<summary>3 · Trace how both service methods are called</summary>

Which method is entered through the Spring-managed service reference? Which one is invoked directly on the same object? Look up the default transaction proxy behavior, then decide where the full unit of work begins.

</details>
