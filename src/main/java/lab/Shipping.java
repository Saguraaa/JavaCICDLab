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

    static String quote(String... args) {
        if (args.length < 1 || args.length > 2) {
            throw new IllegalArgumentException("Expected 1 or 2 arguments, got " + args.length
                    + ". Usage: java -jar shipping.jar <subtotal-in-cents> [--express]");
        }
        if (args.length == 2 && !"--express".equals(args[1])) {
            throw new IllegalArgumentException("Unknown delivery option '" + args[1] + "'. Expected --express.");
        }
        long subtotal;
        try {
            subtotal = Long.parseLong(args[0]);
        } catch (NumberFormatException invalid) {
            throw new IllegalArgumentException("Expected an integer subtotal in cents", invalid);
        }
        long cents = args.length == 2 ? expressFee(subtotal) : fee(subtotal);
        return "Shipping (CNY): " + BigDecimal.valueOf(cents, 2).toPlainString();
    }

    public static void main(String[] args) {
        try {
            System.out.println(quote(args));
        } catch (IllegalArgumentException invalid) {
            System.err.println(invalid.getMessage());
            System.exit(2);
        }
    }
}
