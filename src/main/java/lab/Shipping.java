package lab;

import java.math.BigDecimal;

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

    public static void main(String[] args) {
        boolean express = args.length == 2 && "--express".equals(args[1]);
        if (args.length != 1 && !express) {
            throw new IllegalArgumentException("Usage: java -jar shipping.jar <subtotal-in-cents> [--express]");
        }
        long subtotal = Long.parseLong(args[0]);
        long cents = express ? expressFee(subtotal) : fee(subtotal);
        System.out.println("Shipping (CNY): " + BigDecimal.valueOf(cents, 2).toPlainString());
    }
}
