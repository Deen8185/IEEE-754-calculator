package core;

public class IEEE754Converter {

    /**
     * Converts a double to its 64-bit binary string representation.
     * Example: 1.0 -> "0011111111110000000000000000000000000000000000000000000000000000"
     */
    public static String toBinaryString(double value) {
        long bits = Double.doubleToLongBits(value);
        String binary = Long.toBinaryString(bits);
        // Pad with leading zeros to ensure 64 characters (bits)
        return String.format("%64s", binary).replace(' ', '0');
    }

    /**
     * Converts a 64-bit binary string back to a double.
     * The input must be exactly 64 characters of '0' or '1'.
     */
    public static double fromBinaryString(String binary) {
        if (binary == null || binary.length() != 64) {
            throw new IllegalArgumentException("Binary string must be 64 characters long.");
        }
        // Use Long.parseUnsignedLong to parse the full 64-bit pattern (including sign bit)
        long bits = Long.parseUnsignedLong(binary, 2);
        return Double.longBitsToDouble(bits);
    }

    /**
     * Extracts the Sign (1 bit), Exponent (11 bits), and Mantissa (52 bits) parts from a
     * 64-character binary string. If the input is shorter, it will be left-padded with zeros.
     * This returns a small plain data object with three strings for easy inspection.
     */
    public static IEEEComponents getComponents(String binary) {
        if (binary == null) binary = "";
        if (binary.length() != 64) {
             // Pad with leading zeros if needed so substring calls are safe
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
