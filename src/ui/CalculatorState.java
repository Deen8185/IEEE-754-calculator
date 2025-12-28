package ui;

public class CalculatorState {
    
    public enum Mode {
        DEC_TO_BIN,
        BIN_TO_DEC
    }

    private Mode currentMode = Mode.DEC_TO_BIN;
    private StringBuilder inputBuffer = new StringBuilder("0");
    private int decimalPlaces = -1; // -1 means default/no rounding
    
    public CalculatorState() {}

    public void setMode(Mode mode) {
        this.currentMode = mode;
        clear();
    }

    public Mode getMode() {
        return currentMode;
    }

    public void clear() {
        inputBuffer.setLength(0);
        inputBuffer.append("0");
        decimalPlaces = -1;
    }

    public void append(String str) {
        if (inputBuffer.toString().equals("0") && !str.equals(".")) {
            inputBuffer.setLength(0);
        }
        inputBuffer.append(str);
    }

    public void backspace() {
        if (inputBuffer.length() > 0) {
            inputBuffer.setLength(inputBuffer.length() - 1);
            if (inputBuffer.length() == 0) inputBuffer.append("0");
        }
    }

    public String getCurrentInput() {
        return inputBuffer.toString();
    }
    
    public void setDecimalPlaces(int n) {
        this.decimalPlaces = n;
    }
    
    public int getDecimalPlaces() {
        return decimalPlaces;
    }
}
