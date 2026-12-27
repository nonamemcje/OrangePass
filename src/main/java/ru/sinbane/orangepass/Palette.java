package ru.sinbane.orangepass;

import org.bukkit.ChatColor;
import org.bukkit.Material;

public final class Palette {
    public static final String TITLE = ChatColor.translateAlternateColorCodes('&',
            "&8» &6&lO&e&lRANGE &6&lPASS &8«");
    public static final String PREFIX = ChatColor.translateAlternateColorCodes('&',
            "&6&lOrangePass &8» &f");

    public static final Material BG_ORANGE = Material.ORANGE_STAINED_GLASS_PANE;
    public static final Material BG_YELLOW = Material.YELLOW_STAINED_GLASS_PANE;
    public static final Material LOCK = Material.BARRIER;
    public static final Material AVAILABLE = Material.HONEYCOMB;
    public static final Material DONE = Material.GOLD_INGOT;

    public static String color(String s) {
        return ChatColor.translateAlternateColorCodes('&', s);
    }
}
