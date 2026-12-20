package lab;

public final class ShippingTest {
    public static void main(String[] args) {
        expectFee(0, 800);
        expectFee(9_899, 800);
        expectFee(9_900, 0);
        expectFee(9_901, 0);
        expectFee(Long.MAX_VALUE, 0);
        if (Shipping.expressFee(9_899) != 2_000 || Shipping.expressFee(9_900) != 1_200) {
            throw new AssertionError("Express surcharge must apply on both sides of the threshold");
        }
        try {
            Shipping.fee(-1);
            throw new AssertionError("Negative subtotal was accepted");
        } catch (IllegalArgumentException expected) {
            // Only nonnegative order amounts are valid.
        }
        System.out.println("Shipping tests passed");
    }

    private static void expectFee(long subtotal, long expected) {
        long actual = Shipping.fee(subtotal);
        if (actual != expected) {
            throw new AssertionError("Subtotal " + subtotal + ": expected " + expected + ", got " + actual);
        }
    }
}
