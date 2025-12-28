import core.IEEE754Converter;
import core.IEEE754Converter.IEEEComponents;

/**
 * Simple test runner for beginners.
 * Prints a few example values, shows their IEEE 754 binary form, shows S/E/M parts,
 * and verifies the converter round-trips back to the same value.
 */
public class TestLogic {
    public static void main(String[] args) {
        System.out.println("Simple IEEE 754 Tests (beginner-friendly)");

        double[] examples = new double[] {
            0.0, 1.0, -1.0, 0.1, Double.MAX_VALUE, Double.POSITIVE_INFINITY, Double.NaN
        };

        int failures = 0;
        for (double v : examples) {
            if (!checkRoundTrip(v)) failures++;
            System.out.println();
        }

        System.out.println("Tests complete. Failures: " + failures);
        if (failures > 0) System.exit(1);
    }

    // Runs a readable test for one value and returns true on success
    private static boolean checkRoundTrip(double val) {
        System.out.println("--- Testing: " + val + " ---");

        // Convert to 64-bit binary string
        String bits = IEEE754Converter.toBinaryString(val);
        System.out.println("64-bit binary: " + bits);

        // Show simple components: Sign / Exponent / Mantissa
        IEEEComponents c = IEEE754Converter.getComponents(bits);
        System.out.println("Sign: " + c.sign + "  Exponent: " + c.exponent + "  Mantissa: " + c.mantissa);

        // Convert binary back to double
        double round = IEEE754Converter.fromBinaryString(bits);
        System.out.println("Round-trip value: " + round);

        // Compare with care for NaN and infinities
        boolean ok;
        if (Double.isNaN(val)) {
            ok = Double.isNaN(round);
        } else if (Double.isInfinite(val)) {
            ok = (val == round);
        } else {
            ok = (val == round);
        }

        System.out.println(ok ? "Result: PASS" : "Result: FAIL");
        return ok;
    }
}
