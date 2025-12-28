package core;

public class IEEE754Converter {

    /**
     * Converts a double to its 64-bit binary string representation.
     */
    public static String toBinaryString(double value) {
        long bits = Double.doubleToLongBits(value);
        String binary = Long.toBinaryString(bits);
        // Pad with leading zeros to ensure 64 bits
        return String.format("%64s", binary).replace(' ', '0');
    }

    /**
     * Converts a 64-bit binary string back to a double.
     */
    public static double fromBinaryString(String binary) {
        if (binary == null || binary.length() != 64) {
            throw new IllegalArgumentException("Binary string must be 64 characters long.");
        }
        // Use Long.parseUnsignedLong to handle the full 64-bit range (including sign bit)
        long bits = Long.parseUnsignedLong(binary, 2);
        return Double.longBitsToDouble(bits);
    }

    /**
     * Extracts the Sign (1), Exponent (11), and Mantissa (52) parts.
     */
    public static IEEEComponents getComponents(String binary) {
        if (binary == null || binary.length() != 64) {
             // In case it hasn't been padded yet or is invalid, though we expect valid input here
             binary = String.format("%64s", binary).replace(' ', '0');
        }
        String sign = binary.substring(0, 1);
        String exponent = binary.substring(1, 12);
        String mantissa = binary.substring(12);
        return new IEEEComponents(sign, exponent, mantissa);
    }

    public static class IEEEComponents {
        public final String sign;
        public final String exponent;
        public final String mantissa;

        public IEEEComponents(String sign, String exponent, String mantissa) {
            this.sign = sign;
            this.exponent = exponent;
            this.mantissa = mantissa;
        }

        @Override
        public String toString() {
            return "S:" + sign + " E:" + exponent + " M:" + mantissa;
        }
    }
}
