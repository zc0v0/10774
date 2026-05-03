package com.ruinsexplorer.gui;

import java.awt.Font;
import java.awt.GraphicsEnvironment;

public class FontManager {
    private static Font defaultFont;
    private static Font titleFont;
    private static Font smallFont;
    
    private static final String[] PREFERRED_FONTS = {
        "Microsoft YaHei",
        "SimHei",
        "SimSun",
        "NSimSun",
        "Dialog",
        "SansSerif"
    };

    static {
        initializeFonts();
    }

    private static void initializeFonts() {
        String availableFont = findAvailableFont();
        
        defaultFont = new Font(availableFont, Font.PLAIN, 12);
        titleFont = new Font(availableFont, Font.BOLD, 14);
        smallFont = new Font(availableFont, Font.PLAIN, 10);
    }

    private static String findAvailableFont() {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        String[] availableFonts = ge.getAvailableFontFamilyNames();

        for (String preferredFont : PREFERRED_FONTS) {
            for (String availableFont : availableFonts) {
                if (availableFont.equalsIgnoreCase(preferredFont)) {
                    return preferredFont;
                }
            }
        }

        return Font.SANS_SERIF;
    }

    public static Font getDefaultFont() {
        return defaultFont;
    }

    public static Font getDefaultFont(int style) {
        return new Font(defaultFont.getFontName(), style, defaultFont.getSize());
    }

    public static Font getDefaultFont(int style, float size) {
        return defaultFont.deriveFont(style, size);
    }

    public static Font getTitleFont() {
        return titleFont;
    }

    public static Font getSmallFont() {
        return smallFont;
    }

    public static Font getFont(float size) {
        return defaultFont.deriveFont(size);
    }

    public static Font getFont(int style, float size) {
        return defaultFont.deriveFont(style, size);
    }
}
