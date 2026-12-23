package shop;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Shopping Cart - the System Under Test.
 *
 * Business rules (from the lab specification):
 *   Catalogue : Pen $2, Notebook $5, Backpack $40, Headphones $60.
 *               Maximum 10 of any one item in the cart.
 *   Adding    : Quantity must be at least 1. Adding an item already in the
 *               cart increases its quantity. More than 10 is an error.
 *   Discounts : SAVE10 = 10% off any subtotal.
 *               SAVE20 = 20% off, but only when the subtotal is $100 or more.
 *               Any other code is "Invalid code".
 *   Shipping  : $5, but free when the discounted subtotal is $50 or more.
 *
 * All business logic lives here; step definitions only call these methods.
 */
public class Cart {

    /** Exact error messages (asserted in the Then steps). */
    public static final String ERR_MIN_QUANTITY = "Quantity must be at least 1";
    public static final String ERR_MAX_QUANTITY = "Cannot have more than 10 of any one item";
    public static final String ERR_INVALID_CODE = "Invalid code";

    private static final int MAX_PER_ITEM = 10;
    private static final double SHIPPING_FEE = 5.0;
    private static final double FREE_SHIPPING_THRESHOLD = 50.0;
    private static final double SAVE20_MINIMUM = 100.0;

    private static final Map<String, Integer> CATALOGUE = Map.of(
            "Pen", 2,
            "Notebook", 5,
            "Backpack", 40,
            "Headphones", 60
    );

    /** Insertion-ordered so item counts / listings are predictable. */
    private final Map<String, Integer> items = new LinkedHashMap<>();
    private String discountCode = null;

    /**
     * Add a quantity of an item to the cart. Adding an item already present
     * increases its quantity. Throws if quantity &lt; 1, the item is unknown,
     * or the resulting quantity exceeds 10.
     */
    public void add(String item, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException(ERR_MIN_QUANTITY);
        }
        if (!CATALOGUE.containsKey(item)) {
            throw new IllegalArgumentException("Unknown item: " + item);
        }
        int newQuantity = items.getOrDefault(item, 0) + quantity;
        if (newQuantity > MAX_PER_ITEM) {
            throw new IllegalStateException(ERR_MAX_QUANTITY);
        }
        items.put(item, newQuantity);
    }

    /** Remove an item from the cart entirely (no error if it is not present). */
    public void remove(String item) {
        items.remove(item);
    }

    /**
     * Apply a discount code. Validates the code immediately; the actual
     * monetary effect is computed in {@link #discountedSubtotal()}.
     */
    public void applyCode(String code) {
        if ("SAVE10".equals(code) || "SAVE20".equals(code)) {
            this.discountCode = code;
        } else {
            throw new IllegalArgumentException(ERR_INVALID_CODE);
        }
    }

    public int quantityOf(String item) {
        return items.getOrDefault(item, 0);
    }

    public boolean contains(String item) {
        return items.containsKey(item);
    }

    public int itemTypeCount() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    /** Sum of catalogue price * quantity for every item in the cart. */
    public double subtotal() {
        double sum = 0.0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            sum += CATALOGUE.get(entry.getKey()) * entry.getValue();
        }
        return sum;
    }

    /** Subtotal after any valid, applicable discount code. */
    public double discountedSubtotal() {
        double subtotal = subtotal();
        if ("SAVE10".equals(discountCode)) {
            return subtotal * 0.90;
        }
        if ("SAVE20".equals(discountCode) && subtotal >= SAVE20_MINIMUM) {
            return subtotal * 0.80;
        }
        // SAVE20 below $100, or no code at all: no reduction.
        return subtotal;
    }

    /** $5 shipping, free when the discounted subtotal is $50+. Empty cart ships free. */
    public double shipping() {
        if (isEmpty()) {
            return 0.0;
        }
        return discountedSubtotal() >= FREE_SHIPPING_THRESHOLD ? 0.0 : SHIPPING_FEE;
    }

    /** Final amount payable: discounted subtotal + shipping. Empty cart is $0. */
    public double total() {
        if (isEmpty()) {
            return 0.0;
        }
        return discountedSubtotal() + shipping();
    }
}
