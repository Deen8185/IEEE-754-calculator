package ui;

import javax.swing.*;
import java.awt.*;

public class CustomButton extends JButton {

    private Color normalColor;
    private Color hoverColor;

    public CustomButton(String text, Color baseColor, Color textColor) {
        super(text);
        this.normalColor = baseColor;
        this.hoverColor = baseColor.brighter();
        
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setForeground(textColor);
        setFont(Theme.FONT_BTN);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                setBackground(hoverColor);
                repaint();
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                setBackground(normalColor);
                repaint();
            }
        });
        
        setBackground(normalColor);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int w = getWidth();
        int h = getHeight();
        
        // Shadow/Depth effect
        g2.setColor(getBackground().darker());
        g2.fillRoundRect(0, 3, w, h-3, 10, 10);
        
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, w, h-3, 10, 10);
        
        // Text
        FontMetrics fm = g2.getFontMetrics();
        Rectangle stringBounds = fm.getStringBounds(getText(), g2).getBounds();
        int textX = (w - stringBounds.width) / 2;
        int textY = (h - 3 - stringBounds.height) / 2 + fm.getAscent(); // adjust for depth
        
        g2.setColor(getForeground());
        g2.setFont(getFont());
        g2.drawString(getText(), textX, textY);
        
        g2.dispose();
    }
}
