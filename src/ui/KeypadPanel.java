package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class KeypadPanel extends JPanel {

    private ActionListener listener;

    public KeypadPanel(ActionListener listener) {
        this.listener = listener;
        setLayout(new GridBagLayout());
        setBackground(Theme.BG_BODY);
        setBorder(new EmptyBorder(10, 10, 10, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(4, 4, 4, 4);

        // --- ROW 0: Modes ---
        // BIN -> DEC (Spans 2 cols?) Let's check space.
        // If we have 4 columns total.
        
        // Btn: BIN -> DEC
        addButton("BIN -> DEC", 0, 0, 2, 1, Theme.BTN_ORANGE, Theme.TEXT_BTN_WHITE, gbc);
        
        // Btn: DEC -> BIN
        addButton("DEC -> BIN", 2, 0, 1, 1, Theme.BTN_ORANGE, Theme.TEXT_BTN_WHITE, gbc);
        
        // Btn: ON/C
        addButton("ON/C", 3, 0, 1, 1, Theme.BTN_GREY, Theme.TEXT_BTN_DARK, gbc);

        // --- ROW 1: 7-9, DecPlaces ---
        addButton("7", 0, 1, 1, 1, Theme.BTN_BLUE, Theme.TEXT_BTN_WHITE, gbc);
        addButton("8", 1, 1, 1, 1, Theme.BTN_BLUE, Theme.TEXT_BTN_WHITE, gbc);
        addButton("9", 2, 1, 1, 1, Theme.BTN_BLUE, Theme.TEXT_BTN_WHITE, gbc);
        addButton("Decimal Places", 3, 1, 1, 1, Theme.BTN_GREY, Theme.TEXT_BTN_DARK, gbc);

        // --- ROW 2: 4-6, Arrows ---
        addButton("4", 0, 2, 1, 1, Theme.BTN_BLUE, Theme.TEXT_BTN_WHITE, gbc);
        addButton("5", 1, 2, 1, 1, Theme.BTN_BLUE, Theme.TEXT_BTN_WHITE, gbc);
        addButton("6", 2, 2, 1, 1, Theme.BTN_BLUE, Theme.TEXT_BTN_WHITE, gbc);
        
        // Split Arrow keys in one cell? Or use 2 cells?
        // Let's create a sub-panel for arrows to fit in one cell
        JPanel arrowPanel = new JPanel(new GridLayout(1, 2, 2, 0));
        arrowPanel.setOpaque(false);
        CustomButton leftBtn = new CustomButton("\u2190", Theme.BTN_GREY, Theme.TEXT_BTN_DARK);
        CustomButton rightBtn = new CustomButton("\u2192", Theme.BTN_GREY, Theme.TEXT_BTN_DARK);
        leftBtn.addActionListener(e -> listener.actionPerformed(new java.awt.event.ActionEvent(this, 0, "LEFT")));
        rightBtn.addActionListener(e -> listener.actionPerformed(new java.awt.event.ActionEvent(this, 0, "RIGHT")));
        
        arrowPanel.add(leftBtn);
        arrowPanel.add(rightBtn);
        
        gbc.gridx = 3; gbc.gridy = 2; gbc.gridwidth = 1; gbc.gridheight = 1;
        gbc.weightx = 1.0; gbc.weighty = 1.0;
        add(arrowPanel, gbc);

        // --- ROW 3: 1-3, Enter (Start) ---
        addButton("1", 0, 3, 1, 1, Theme.BTN_BLUE, Theme.TEXT_BTN_WHITE, gbc);
        addButton("2", 1, 3, 1, 1, Theme.BTN_BLUE, Theme.TEXT_BTN_WHITE, gbc);
        addButton("3", 2, 3, 1, 1, Theme.BTN_BLUE, Theme.TEXT_BTN_WHITE, gbc);
        
        // Enter occupies a single row now so NEG can fit below
        addButton("ENTER", 3, 3, 1, 1, Theme.BTN_DARK_BLUE, Theme.TEXT_BTN_WHITE, gbc);

        // --- ROW 4: 0, ., S, NEG ---
        addButton("0", 0, 4, 1, 1, Theme.BTN_BLUE, Theme.TEXT_BTN_WHITE, gbc);
        addButton(".", 1, 4, 1, 1, Theme.BTN_BLUE, Theme.TEXT_BTN_WHITE, gbc);
        addButton("S", 2, 4, 1, 1, Theme.BTN_BLUE, Theme.TEXT_BTN_WHITE, gbc);
        addButton("NEG", 3, 4, 1, 1, Theme.BTN_GREY, Theme.TEXT_BTN_DARK, gbc);
    }

    private void addButton(String text, int x, int y, int w, int h, Color bg, Color fg, GridBagConstraints gbc) {
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = w;
        gbc.gridheight = h;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        // Clean up command for listener (remove HTML tags for logic)
        String command = text.replaceAll("<[^>]*>", "").replace("\n", " ");
        if (text.contains("Decimal")) command = "DEC_PLACES";
        
        CustomButton btn = new CustomButton(text, bg, fg);
        btn.setActionCommand(command);
        btn.addActionListener(listener);
        
        // Adjust font for long text
        if (text.length() > 5) {
             btn.setFont(Theme.FONT_BTN_SMALL);
        }

        add(btn, gbc);
    }
}
