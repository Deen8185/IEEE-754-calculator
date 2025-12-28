package ui;

import core.IEEE754Converter;
import core.IEEE754Converter.IEEEComponents;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Simple Calculator Frame
 * - Uses a StringBuilder 'buffer' to store current input/result
 * - Maintains a cursor position 'cursorPos' used for arrow navigation and insertion
 * This is kept intentionally simple so learners can follow the logic.
 */
public class CalculatorFrame extends JFrame {

    private DisplayPanel display;
    private CalculatorState state;
    private StringBuilder buffer; // Local editing buffer
    private int cursorPos = 0; // Cursor position within the buffer (0..length)

    public CalculatorFrame() {
        setTitle("IEEE 754 Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 600);
        setLocationRelativeTo(null); // Center
        setResizable(false);

        state = new CalculatorState();
        buffer = new StringBuilder("0");
        cursorPos = buffer.length();

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Theme.BG_BODY);

        display = new DisplayPanel();
        mainPanel.add(display, BorderLayout.NORTH);
        updateDisplay();

        KeypadPanel keypad = new KeypadPanel(this::onKeyAction);
        mainPanel.add(keypad, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    private void onKeyAction(ActionEvent e) {
        String cmd = e.getActionCommand();

        switch (cmd) {
            case "BIN -> DEC":
                state.setMode(CalculatorState.Mode.BIN_TO_DEC);
                display.setMode("BIN -> DEC");
                display.setStatus("Mode: Binary to Decimal");
                resetBuffer();
                break;
            case "DEC -> BIN":
                state.setMode(CalculatorState.Mode.DEC_TO_BIN);
                display.setMode("DEC -> BIN");
                display.setStatus("Mode: Decimal to Binary");
                resetBuffer();
                break;
            case "ON/C":
                state.clear();
                resetBuffer();
                break;
            case "ENTER":
                performConversion();
                break;
            case "S":
                showSignBit();
                break;
            case "DEC_PLACES":
                promptDecimalPlaces();
                break;
            case "LEFT":
                if (cursorPos > 0) cursorPos--;
                updateDisplay();
                break;
            case "RIGHT":
                if (cursorPos < buffer.length()) cursorPos++;
                updateDisplay();
                break;
            case "NEG":
                toggleNegative();
                break;
            default:
                // Digits and Dot
                handleInput(cmd);
                break;
        }
    }

    private void toggleNegative() {
        if (buffer.length() == 0) return;
        if (buffer.toString().startsWith("-")) {
            buffer.deleteCharAt(0);
            if (cursorPos > 0) cursorPos--;
        } else {
            buffer.insert(0, "-");
            cursorPos++; // shift cursor right
        }
        updateDisplay();
        display.setStatus("Toggled sign");
    }

    // Insert input at the cursor position (so arrows can move and insert in the middle)
    private void handleInput(String cmd) {
        if (buffer.toString().equals("0") && !cmd.equals(".")) {
            buffer.setLength(0);
            cursorPos = 0;
        }
        buffer.insert(cursorPos, cmd);
        cursorPos += cmd.length();
        updateDisplay();
    }

    // A very simple caret: we draw a '|' character at the cursor position so the user sees where input will go.
    private void updateDisplay() {
        String s = buffer.toString();
        String shown;
        if (cursorPos >= 0 && cursorPos <= s.length()) {
            shown = s.substring(0, cursorPos) + "|" + s.substring(cursorPos);
        } else {
            shown = s;
        }
        display.setText(shown);
    }

    private void performConversion() {
        String input = buffer.toString();
        try {
            if (state.getMode() == CalculatorState.Mode.DEC_TO_BIN) {
                // Input is Decimal -> Show Binary
                double val = Double.parseDouble(input);
                String binary = IEEE754Converter.toBinaryString(val);
                // Keep buffer as result
                buffer.setLength(0);
                buffer.append(binary);
                cursorPos = buffer.length();
                updateDisplay();
                display.setStatus("Converted to IEEE 754 Binary");

            } else {
                // Input is Binary -> Show Decimal
                // Clean input of spaces if any
                String cleanBin = input.replaceAll("\\s+", "");
                double val = IEEE754Converter.fromBinaryString(cleanBin);

                String resultStr;
                if (state.getDecimalPlaces() >= 0) {
                    resultStr = String.format("%." + state.getDecimalPlaces() + "f", val);
                } else {
                    resultStr = String.valueOf(val);
                }

                buffer.setLength(0);
                buffer.append(resultStr);
                cursorPos = buffer.length();
                updateDisplay();
                display.setStatus("Converted to Decimal");
            }
        } catch (NumberFormatException ex) {
            display.setStatus("Error: Invalid Input");
        } catch (Exception ex) {
            display.setStatus("Error: " + ex.getMessage());
        }
    }

    private void showSignBit() {
        // Parse current buffer as result of conversion or input?
        // Logic: "Display the sign bit of the converted binary number"
        // If we represent a number, we find its sign.
        try {
            String current = buffer.toString().replaceAll("\\s+", "");
            // Check if it's already binary (length 64) OR decimal
            // This is tricky. Let's assume current Display content is the "Number".

            // If we are in DEC_TO_BIN mode, user types Decimal. Sign is from that decimal.
            // If we are in BIN_TO_DEC mode, user types Binary. Sign is 1st bit.

            String signBit = "0";
            if (state.getMode() == CalculatorState.Mode.DEC_TO_BIN) {
                // Decimal Input
                double val = Double.parseDouble(current);
                // 0 is pos, -0 is neg.
                // Use raw bits to be sure
                long bits = Double.doubleToLongBits(val);
                signBit = ((bits >>> 63) == 0) ? "0" : "1";
            } else {
                // Binary Input?
                if (current.length() == 64) {
                    signBit = current.substring(0, 1);
                } else {
                    // Maybe it's not full 64 bits yet?
                    // Or maybe result was Decimal?
                    // Let's try parsing as double first
                    try {
                        double val = Double.parseDouble(current);
                        long bits = Double.doubleToLongBits(val);
                        signBit = ((bits >>> 63) == 0) ? "0" : "1";
                    } catch (Exception e) {
                        // Fallback
                        signBit = "?";
                    }
                }
            }

            String msg = signBit.equals("0") ? "0 (+ve)" : "1 (-ve)";
            display.setStatus("Sign Bit: " + msg);
            JOptionPane.showMessageDialog(this, "Sign Bit: " + msg, "Sign Info", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            display.setStatus("Cannot determine sign");
        }
    }

    private void promptDecimalPlaces() {
        String result = JOptionPane.showInputDialog(this, "Enter decimal places for result:");
        if (result != null) {
            try {
                int places = Integer.parseInt(result);
                state.setDecimalPlaces(places);
                display.setStatus("Rounding set to " + places);
            } catch (NumberFormatException e) {
                display.setStatus("Invalid number");
            }
        }
    }

    private void resetBuffer() {
        buffer.setLength(0);
        buffer.append("0");
        cursorPos = buffer.length();
        updateDisplay();
    }

    public static void main(String[] args) {
        // Set Look and Feel to System to make window decorations nice
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            new CalculatorFrame().setVisible(true);
        });
    }
}
