package ui;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class DisplayPanel extends JPanel {

    private JLabel modeLabel;
    private JTextField mainDisplay;
    private JLabel statusLabel; // For "S" key output or Errors

    public DisplayPanel() {
        setLayout(new BorderLayout(5, 5));
        setBackground(Theme.BG_SCREEN_BEZEL);
        setBorder(new CompoundBorder(
            new EmptyBorder(15, 15, 5, 15),
            new LineBorder(Color.GRAY, 1, true) // Inner bezel
        ));
         
        JPanel innerLcd = new JPanel(new BorderLayout());
        innerLcd.setBackground(Theme.BG_DISPLAY);
        innerLcd.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Mode indicator
        modeLabel = new JLabel("DEC -> BIN");
        modeLabel.setFont(Theme.FONT_BTN_SMALL);
        modeLabel.setForeground(Theme.TEXT_LCD.brighter());
        innerLcd.add(modeLabel, BorderLayout.NORTH);
        
        // Main Display
        mainDisplay = new JTextField("0");
        mainDisplay.setFont(Theme.FONT_DISPLAY);
        mainDisplay.setBackground(Theme.BG_DISPLAY);
        mainDisplay.setForeground(Theme.TEXT_LCD);
        mainDisplay.setBorder(null);
        mainDisplay.setHorizontalAlignment(SwingConstants.RIGHT);
        mainDisplay.setEditable(false); // We control it via keypad
        innerLcd.add(mainDisplay, BorderLayout.CENTER);
        
        // Status / Sign info
        statusLabel = new JLabel(" ");
        statusLabel.setFont(Theme.FONT_BTN_SMALL);
        statusLabel.setForeground(Theme.ACCENT_ORANGE);
        statusLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        innerLcd.add(statusLabel, BorderLayout.SOUTH);
        
        add(innerLcd, BorderLayout.CENTER);
    }
    
    public void setText(String text) {
        mainDisplay.setText(text);
    }
    
    public void setMode(String mode) {
        modeLabel.setText(mode);
    }
    
    public void setStatus(String status) {
        statusLabel.setText(status);
        // Clear status after 3 seconds
        Timer t = new Timer(3000, e -> statusLabel.setText(" "));
        t.setRepeats(false);
        t.start();
    }
}
