package legacy.orders.legacy;

public final class LegacyDiscountPolicy {
    private LegacyDiscountPolicy() {
    }

    public static long discountFor(String tier, int quantity, long subtotal) {
        // The cash desk applies only one discount. VIP takes precedence over bulk pricing.
        if ("VIP".equalsIgnoreCase(tier)) {
            return subtotal / 10;
        }
        if (quantity >= 5) {
            return subtotal / 20;
        }
        return 0;
    }
}
