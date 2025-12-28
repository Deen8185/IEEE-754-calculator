import core.IEEE754Converter;
import core.IEEE754Converter.IEEEComponents;

public class TestLogic {
    public static void main(String[] args) {
        System.out.println("Running IEEE 754 Logic Tests...");
        
        testValue(0.0);
        testValue(1.0);
        testValue(-1.0);
        testValue(0.1);
        testValue(Double.MAX_VALUE);
        testValue(Double.POSITIVE_INFINITY);
        testValue(Double.NaN);

        System.out.println("All Tests Finished.");
    }

    private static void testValue(double val) {
        System.out.println("--------------------------------------------------");
        System.out.println("Testing Value: " + val);
        
        // 1. To Binary
        String binary = IEEE754Converter.toBinaryString(val);
        System.out.println("Binary (64): " + binary);

        // 2. Components
        IEEEComponents comps = IEEE754Converter.getComponents(binary);
        System.out.println("Components:  " + comps);

        // 3. From Binary (Round Trip)
        double result = IEEE754Converter.fromBinaryString(binary);
        System.out.println("Round Trip:  " + result);

        // Verification
        /*
          Note: Double.NaN != Double.NaN, so we use logic
        */
        boolean equal = (Double.isNaN(val) && Double.isNaN(result)) || (val == result);
        
        if (equal) {
            System.out.println("[PASS]");
        } else {
            System.out.println("[FAIL] Expected " + val + " but got " + result);
            System.exit(1);
        }
    }
}
