package lab;

public final class ShippingTest {
    public static void main(String[] args) {
        expectFee(0, 800);
        expectFee(9_899, 800);
        expectFee(9_900, 0);
        expectFee(9_901, 0);
        expectFee(Long.MAX_VALUE, 0);
        expectExpressFee(0, 2_000);
        expectExpressFee(9_899, 2_000);
        expectExpressFee(9_900, 1_200);
        expectExpressFee(Long.MAX_VALUE, 1_200);
        try {
            Shipping.expressFee(-1);
            throw new AssertionError("Negative express subtotal was accepted");
        } catch (IllegalArgumentException expected) {
            // Express delivery follows the same rules as standard delivery.
        }
        try {
            Shipping.fee(-1);
            throw new AssertionError("Negative subtotal was accepted");
        } catch (IllegalArgumentException expected) {
            // Only nonnegative order amounts are valid.
        }
        expectQuote("Shipping (CNY): 8.00", "9899");
        expectQuote("Shipping (CNY): 20.00", "9899", "--express");
        expectQuote("Shipping (CNY): 0.00", "9900");
        expectQuote("Shipping (CNY): 12.00", "9900", "--express");
        expectInvalid("Expected 1 or 2 arguments");
        expectInvalid("Expected 1 or 2 arguments", "9900", "--express", "extra");
        expectInvalid("Unknown delivery option", "9900", "--other");
        expectInvalid("Expected an integer", "abc");
        expectInvalid("Subtotal must be nonnegative", "-1", "--express");
        System.out.println("Shipping tests passed.");
    }

    private static void expectQuote(String expected, String... args) {
        String actual = Shipping.quote(args);
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }

    private static void expectInvalid(String reason, String... args) {
        try {
            Shipping.quote(args);
            throw new AssertionError("Expected rejection: " + reason);
        } catch (IllegalArgumentException invalid) {
            if (!invalid.getMessage().startsWith(reason)) {
                throw new AssertionError("Unexpected rejection", invalid);
            }
        }
    }

    private static void expectExpressFee(long subtotal, long expected) {
        long actual = Shipping.expressFee(subtotal);
        if (actual != expected) {
            throw new AssertionError("Express subtotal " + subtotal + ": expected " + expected + ", got " + actual);
        }
    }

    private static void expectFee(long subtotal, long expected) {
        long actual = Shipping.fee(subtotal);
        if (actual != expected) {
            throw new AssertionError("Subtotal " + subtotal + ": expected " + expected + ", got " + actual);
        }
    }
}
