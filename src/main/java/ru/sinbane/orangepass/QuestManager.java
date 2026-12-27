package ru.sinbane.orangepass;

import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class QuestManager {
    private final List<Quest> quests = new ArrayList<>();

    public void load(OrangePassPlugin plugin) {
        quests.clear();
        List<Map<?, ?>> list = plugin.getConfig().getMapList("quests");
        if (list == null) return;

        int idx = 1;
        for (Map<?, ?> raw : list) {
            ConfigurationSection sec = plugin.getConfig().createSection("tmp" + idx, raw);

            String tier = sec.getString("tier", "easy");
            String title = sec.getString("title", "Задание " + idx);
            Material mat = Material.matchMaterial(sec.getString("material", "STONE"));
            if (mat == null) mat = Material.STONE;
            int amount = sec.getInt("amount", 1);
            String desc = sec.getString("description", "Принеси " + amount + "x " + mat.name());
            String rewardText = sec.getString("reward-text", "Награда");

            List<String> cmds = new ArrayList<>(sec.getStringList("rewards"));

            quests.add(new Quest(idx, tier, title, mat, amount, desc, rewardText, cmds));
            idx++;
        }
    }

    public List<Quest> getQuests() {
        return quests;
    }
}
