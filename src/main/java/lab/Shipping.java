package lab;

public final class Shipping {
    private static final long FREE_SHIPPING_CENTS = 9_900;
    private static final long STANDARD_FEE_CENTS = 800;
    private static final long EXPRESS_SURCHARGE_CENTS = 1_200;

    private Shipping() {}

    public static long fee(long subtotalCents) {
        if (subtotalCents < 0) {
            throw new IllegalArgumentException("Subtotal must be nonnegative");
        }
        return subtotalCents >= FREE_SHIPPING_CENTS ? 0 : STANDARD_FEE_CENTS;
    }

    /** Express delivery costs the standard fee plus a fixed CNY 12 surcharge. */
    public static long expressFee(long subtotalCents) {
        return fee(subtotalCents) + EXPRESS_SURCHARGE_CENTS;
    }
}
