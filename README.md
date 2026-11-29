# Patch Attribution Review

A small Java 25 demonstration of patch attribution, inspired by Goel, Steenhoek, and Hu (2026). It uses a discount calculator to show how reverting individual patch blocks and adding an edge-case test can reveal the effects of a needed fix and an unrequested change.

## What this demonstrates

- **Patch Block A** implements the discount fix.
- **Patch Block B** adds behavior for empty orders.
- `PatchAttributionRunner` runs the existing tests against the full patch and versions with each block reverted, then checks an empty-order edge case.

This is an illustrative example, not a reproduction of the paper's empirical study.

## Requirements

Install JDK 25 and ensure `java` and `javac` resolve to Java 25. Check their versions with:

```powershell
java -version
javac -version
```

## Run the prebuilt JAR

Download [Patch-Attribution-Review.jar](https://github.com/polarvapourer/Patch-Attribution-Review/releases/download/v1.0.0/Patch-Attribution-Review.jar) from the [latest GitHub release](https://github.com/polarvapourer/Patch-Attribution-Review/releases/latest). Java 25 is required.

```powershell
java -jar patch-attribution-review.jar
```

## Build and run from source

From the project root, compile and run:

```powershell
javac -d out src/*.java
java -cp out PatchAttributionRunner
```

## Expected results

- The full patch passes the existing tests.
- Reverting Block A fails a discount assertion: expected `64.0`, but got `60.0`.
- Reverting Block B leaves the existing tests passing.
- The added empty-order test reports `IllegalArgumentException: Order must contain at least one item.`

These results illustrate how reverting patch blocks and testing an edge case can expose the effects of individual changes.

## Reference

Goel, A., Steenhoek, B., and Hu, X. (2026). “How Much Do Coding Agents Over-Edit, and Why? An Empirical Study of Unneeded Edits in Repository-Level Agent Patches.” [arXiv:2611.34875](https://arxiv.org/abs/2611.34875).