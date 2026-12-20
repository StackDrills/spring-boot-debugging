<img src=".github/mark.svg" alt="StackDrills" width="64">

# StackDrills · Spring Boot debugging practice

**01 / The order that shouldn't exist** · 25 minutes · JDK 21

A shopper sees “Payment declined” and closes the tab. Later, the rejected order appears in their history. A teammate blames the browser cache. What evidence would settle the question?

This free practice case includes a real Spring Boot application, one intentional bug, four tests, progressive hints and a self-assessment. All data stays in memory. The payment simulator makes no external calls.

## Before you start the clock

Download the repository using **Code → Download ZIP** and extract it, or clone it. Open a terminal in the folder containing this README. Run `java -version` and `javac -version`. Both should report Java 21. If either is missing, install a JDK 21 and open a fresh terminal. The Maven wrapper downloads the build tools and dependencies on first use. You don't need Docker or a separate database.

**macOS or Linux**

```sh
cd challenge-01
sh mvnw test
```

**Windows PowerShell**

```powershell
cd challenge-01
.\mvnw.cmd test
```

**Your starting point is a failed build.** Look for four tests, one failure and zero errors. The failing test is `declinedOrderMustNotAppearInHistory`. If the build stops earlier, check the JDK with `sh mvnw -v` or `.\mvnw.cmd -v` and confirm the first run has internet access. Setup time doesn't count.

## Start the 25-minute challenge

| Minutes | Task |
| --- | --- |
| 0–5 | Read the [incident report](challenge-01/INCIDENT.md) and reproduce the symptom. |
| 5–15 | Trace the request. Use a breakpoint to test your hypothesis. |
| 15–22 | Make the smallest service change you can. Rerun all four unchanged tests. |
| 22–25 | Explain what happened and how you verified the fix. |

Open `challenge-01/pom.xml` in your IDE to debug. If you're stuck, open the [hints](challenge-01/HINTS.md) one at a time. After your attempt, use the [interview questions](docs/interview-questions.md) and [scorecard](docs/scoring-guide.md).

## How did it go?

[Share feedback on Challenge 01](https://docs.google.com/forms/d/e/1FAIpQLSe_Qup1yqmr-qOFuLrVsUE7242bAdvZgXV_SzKO8abF5qBhMg/viewform) · About a minute. No sign-in required. Leave your email blank to respond anonymously. If you got stuck during setup, we'd like to hear about that too.

Prefer to report a problem publicly? Choose **Issues → New issue → Challenge feedback**. Please leave out solutions and personal details.
