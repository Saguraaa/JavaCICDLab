package lab;

import java.math.BigDecimal;

public final class ShippingCli {
    private ShippingCli() {}

    static String quote(String... args) {
        if (args.length < 1 || args.length > 2) {
            throw new IllegalArgumentException("Expected 1 or 2 arguments, got " + args.length
                    + ". Usage: java -jar shipping.jar <subtotal-in-cents> [--express]");
        }
        if (args.length == 2 && !"--express".equals(args[1])) {
            throw new IllegalArgumentException("Unknown delivery option. Expected --express.");
        }
        long subtotal;
        try {
            subtotal = Long.parseLong(args[0]);
        } catch (NumberFormatException invalid) {
            throw new IllegalArgumentException("Expected an integer subtotal in cents", invalid);
        }
        long cents = args.length == 2 ? Shipping.expressFee(subtotal) : Shipping.fee(subtotal);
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
