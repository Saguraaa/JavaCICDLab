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
        expectRejection("negative express subtotal", () -> Shipping.expressFee(-1));
        expectRejection("negative subtotal", () -> Shipping.fee(-1));
        expectQuote("Shipping (CNY): 8.00", "9899");
        expectQuote("Shipping (CNY): 20.00", "9899", "--express");
        expectQuote("Shipping (CNY): 0.00", "9900");
        expectQuote("Shipping (CNY): 12.00", "9900", "--express");
        expectRejection("missing amount", () -> ShippingCli.quote());
        expectRejection("extra argument", () -> ShippingCli.quote("9900", "--express", "extra"));
        expectRejection("unknown flag", () -> ShippingCli.quote("9900", "--other"));
        expectRejection("non-numeric input", () -> ShippingCli.quote("abc"));
        expectRejection("negative subtotal CLI", () -> ShippingCli.quote("-1", "--express"));
        System.out.println("Shipping tests passed.");
    }

    private static void expectQuote(String expected, String... args) {
        String actual = ShippingCli.quote(args);
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }

    private static void expectRejection(String scenario, Runnable operation) {
        try {
            operation.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Expected rejection for " + scenario);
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
