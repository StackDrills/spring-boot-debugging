# Mock interview · Debrief

Start with a one-minute answer covering the symptom, cause, smallest fix and test evidence.

1. Could the customer be seeing a stale browser response? How did you check?
2. Why is a generated ID insufficient evidence of a committed row?
3. What happens if the service catches the payment exception and returns normally?
4. How could a test accidentally provide behavior that production lacks?
5. What would you do if the payment provider authorized the charge but the database commit failed?

**Optional extension** · Write a fifth test that submits two declined requests followed by one approval. Assert that the only stored order is the approved one. Avoid assuming consecutive IDs.
