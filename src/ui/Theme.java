package ui;

import java.awt.Color;
import java.awt.Font;

public class Theme {
    // Main UI Colors from Image
    public static final Color BG_BODY = new Color(240, 240, 245); // Light plastic shell
    public static final Color BG_SCREEN_BEZEL = new Color(220, 220, 225);
    public static final Color BG_DISPLAY = new Color(225, 230, 225); // LCD-ish
    
    // Button Colors
    public static final Color BTN_ORANGE = new Color(230, 110, 30); // Mode buttons
    public static final Color BTN_BLUE = new Color(74, 105, 137);   // Blue accents (Number pad, Enter)
    public static final Color BTN_GREY = new Color(220, 220, 220); // Standard
    public static final Color BTN_DARK_BLUE = new Color(50, 80, 110); // Enter key dark
    
    // Text
    public static final Color TEXT_LCD = new Color(40, 45, 40);
    public static final Color TEXT_BTN_WHITE = new Color(255, 255, 255);
    public static final Color TEXT_BTN_DARK = new Color(50, 50, 50);
    
    // Accents
    public static final Color ACCENT_ORANGE = BTN_ORANGE;

    // Fonts
    public static final Font FONT_DISPLAY = new Font("Consolas", Font.BOLD, 24);
    public static final Font FONT_BTN = new Font("SansSerif", Font.BOLD, 18);
    public static final Font FONT_BTN_SMALL = new Font("SansSerif", Font.BOLD, 12);
}
