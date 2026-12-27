package ru.sinbane.orangepass;

import org.bukkit.Material;

import java.util.List;

public class Quest {
    public final int id;
    public final String tier;
    public final String title;
    public final Material material;
    public final int amount;
    public final String description;
    public final String rewardText;
    public final List<String> rewardCommands;

    public Quest(int id, String tier, String title, Material material, int amount,
                 String description, String rewardText, List<String> rewardCommands) {
        this.id = id;
        this.tier = tier;
        this.title = title;
        this.material = material;
        this.amount = amount;
        this.description = description;
        this.rewardText = rewardText;
        this.rewardCommands = rewardCommands;
    }

    public String tierColor() {
        switch (tier) {
            case "easy": return "&a";
            case "normal": return "&e";
            case "hard": return "&6";
            case "final": return "&c";
            case "bonus": return "&d";
            default: return "&f";
        }
    }
}
