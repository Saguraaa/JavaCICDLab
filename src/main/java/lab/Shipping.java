package lab;

import java.math.BigDecimal;

public final class Shipping {
    private static final long FREE_SHIPPING_CENTS = 9_900;
    private static final long STANDARD_FEE_CENTS = 800;

    private Shipping() {}

    public static long fee(long subtotalCents) {
        if (subtotalCents < 0) {
            throw new IllegalArgumentException("Subtotal must be nonnegative");
        }
        return subtotalCents >= FREE_SHIPPING_CENTS ? 0 : STANDARD_FEE_CENTS;
    }

    /** Express delivery costs the standard fee plus a fixed CNY 12 surcharge. */
    public static long expressFee(long subtotalCents) {
        return fee(subtotalCents) + 1_200;
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            throw new IllegalArgumentException("Usage: java -jar shipping.jar <subtotal-in-cents>");
        }
        long subtotal = Long.parseLong(args[0]);
        System.out.println("Shipping (CNY): " + BigDecimal.valueOf(fee(subtotal), 2).toPlainString());
    }
}
