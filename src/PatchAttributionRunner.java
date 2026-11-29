// @Author: Ibrahim Bashir
// @Date: 29 November 2026
// @Version: 1.0.0
// This code runs the test suite while reverting each patch block one by one to reveal which edits are actually verified by existing tests.

import java.util.List;

public class PatchAttributionRunner {

    public static void main(String[] args) {
        System.out.println("=== Step 1: Run Existing Tests on Full AI Patch (Block A + Block B) ===");
        runAttributionCheck("Full AI Patch (Block A + Block B)", true, true, false);

        System.out.println("\n=== Step 2: Revert Block A (Discount Fix) in Isolation ===");
        runAttributionCheck("Revert Block A (Only Block B active)", false, true, false);

        System.out.println("\n=== Step 3: Revert Block B (Empty List Change) in Isolation ===");
        runAttributionCheck("Revert Block B (Only Block A active)", true, false, false);

        System.out.println("\n=== Step 4: Reviewer Reads Diff & Adds Edge-Case Test for Empty Lists ===");
        runAttributionCheck("Full AI Patch WITH New Empty-List Test", true, true, true);
    }

    /**
     * Runs the active tests against a specific combination of patch blocks and prints PASS or FAIL.
     */
    private static void runAttributionCheck(
            String scenarioName,
            boolean blockA,
            boolean blockB,
            boolean includeReviewerEdgeCaseTest) {

        OrderSummary service = new OrderSummary(blockA, blockB);

        try {
            // Existing regression test (Patch Block C)
            testStandardDiscountCalculation(service);

            // New test added by a human reviewer after reading the diff
            if (includeReviewerEdgeCaseTest) {
                testEmptyListReturnsZero(service);
            }

            System.out.println("[PASS] " + scenarioName + " -> All active tests passed.");
        } catch (AssertionError | RuntimeException e) {
            System.out.println("[FAIL] " + scenarioName + " -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /**
     * Patch Block C: Verifies that 20% off £80.00 (£50 + £30) equals £64.00.
     */
    private static void testStandardDiscountCalculation(OrderSummary service) {
        double result = service.calculateTotal(List.of(50.0, 30.0), 20.0);
        check(Math.abs(result - 64.0) < 0.0001,
                "Expected 64.0 after 20% discount, but got " + result);
    }

    /**
     * Reviewer-added test: Verifies that an empty list returns 0.0 instead of throwing an error.
     */
    private static void testEmptyListReturnsZero(OrderSummary service) {
        double result = service.calculateTotal(List.of(), 10.0);
        check(Math.abs(result - 0.0) < 0.0001,
                "Expected 0.0 for empty item list, but got " + result);
    }

    /**
     * Simple assertion helper that always runs (no special JVM flags required).
     */
    private static void check(boolean condition, String failureMessage) {
        if (!condition) {
            throw new AssertionError(failureMessage);
        }
    }
}