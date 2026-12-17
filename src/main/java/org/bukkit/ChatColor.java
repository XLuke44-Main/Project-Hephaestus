package org.bukkit;

import java.util.HashMap;
import java.util.Map;

public enum ChatColor {

    BLACK(0x0),

    DARK_BLUE(0x1),

    DARK_GREEN(0x2),

    DARK_AQUA(0x3),

    DARK_RED(0x4),

    DARK_PURPLE(0x5),

    GOLD(0x6),

    GRAY(0x7),

    DARK_GRAY(0x8),

    BLUE(0x9),

    GREEN(0xA),

    AQUA(0xB),

    RED(0xC),

    LIGHT_PURPLE(0xD),

    YELLOW(0xE),

    WHITE(0xF);

    private final int code;
    private final static Map<Integer, ChatColor> colors = new HashMap<Integer, ChatColor>();

    private ChatColor(final int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    @Override
    public String toString() {
        return String.format("\u00A7%x", code);
    }

    public static ChatColor getByCode(final int code) {
        return colors.get(code);
    }

    public static String stripColor(final String input) {
        if (input == null) {
            return null;
        }

        return input.replaceAll("(?i)\u00A7[0-F]", "");
    }

    static {
        for (ChatColor color : ChatColor.values()) {
            colors.put(color.getCode(), color);
        }
    }

    public static String translateAlternateColorCodes(char altColorChar, String textToTranslate) {
        char[] charArray = textToTranslate.toCharArray();
        for (int i = 0; i < charArray.length - 1; i++) {
            if (charArray[i] == altColorChar && "0123456789AaBbCcDdEeFf".indexOf(charArray[i + 1]) > -1) {
                charArray[i] = '\u00A7';
                charArray[i + 1] = Character.toLowerCase(charArray[i + 1]);
            }
        }
        return new String(charArray);
    }
}
