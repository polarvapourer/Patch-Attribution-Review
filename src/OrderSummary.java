// @Author: Ibrahim Bashir
// @Date: 29 November 2026
// @Version: 1.0.0
// This code simulates the production discount calculator with switches to toggle the real bug fix (Block A) and the unrequested empty-list change (Block B) on or off.

import java.util.List;

public class OrderSummary {

    // Toggle for Patch Block A: the actual bug fix for calculating percentage discounts.
    private final boolean applyBlockA_DiscountFix;

    // Toggle for Patch Block B: an unrequested edit that rejects empty item lists.
    private final boolean applyBlockB_EmptyListChange;

    // Constructor lets our runner test different combinations of the AI patch blocks.
    public OrderSummary(boolean applyBlockA_DiscountFix, boolean applyBlockB_EmptyListChange) {
        this.applyBlockA_DiscountFix = applyBlockA_DiscountFix;
        this.applyBlockB_EmptyListChange = applyBlockB_EmptyListChange;
    }

    /**
     * Calculates the final total for a list of item prices after a percentage discount.
     *
     * @param prices          List of item prices (e.g., [50.0, 30.0]).
     * @param discountPercent Discount percentage (e.g., 20.0 means 20% off).
     * @return The discounted total price.
     */
    public double calculateTotal(List<Double> prices, double discountPercent) {
        // --- PATCH BLOCK B (Unrequested edge-case change) ---
        // Originally, an empty list returned 0.0. The AI agent added this exception
        // on its own without being asked.
        if (applyBlockB_EmptyListChange && (prices == null || prices.isEmpty())) {
            throw new IllegalArgumentException("Order must contain at least one item.");
        }

        // Add up all item prices in the list.
        double subtotal = 0.0;
        if (prices != null) {
            for (double price : prices) {
                subtotal += price;
            }
        }

        // --- PATCH BLOCK A (The real bug fix) ---
        if (applyBlockA_DiscountFix) {
            // Fixed math: 80.0 * (1 - 0.20) = 64.0
            return subtotal * (1.0 - (discountPercent / 100.0));
        } else {
            // Original bug: subtracted 20.0 directly instead of 20% (80.0 - 20.0 = 60.0)
            return subtotal - discountPercent;
        }
    }
}