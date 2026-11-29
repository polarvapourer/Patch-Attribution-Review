# Patch Attribution Review

A small Java 25 demonstration of patch attribution, inspired by Goel, Steenhoek, and Hu (2026). It uses a discount calculator to show how reverting individual patch blocks can help distinguish a needed fix from an unrequested change.

## What this demonstrates

- **Patch Block A** implements the discount fix.
- **Patch Block B** adds behavior for empty orders.
- `PatchAttributionRunner` tests the full patch, then reverts each block in isolation. It also checks an empty-order edge case.

This is a small illustrative example, not a reproduction of the paper's empirical study.

## Requirements

Install JDK 25 and make sure both `javac` and `java` use Java 25. Check with:

```powershell
javac -version
java -version