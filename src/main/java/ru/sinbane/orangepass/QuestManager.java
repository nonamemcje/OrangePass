package ru.sinbane.orangepass;

import org.bukkit.Material;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class QuestManager {
    private final List<Quest> quests = new ArrayList<>();

    public void load(OrangePassPlugin plugin) {
        quests.clear();
        List<?> list = plugin.getConfig().getList("quests");
        if (list == null) return;

        int idx = 1;
        for (Object o : list) {
            if (!(o instanceof Map)) continue;
            Map<?, ?> map = (Map<?, ?>) o;

            String tier = String.valueOf(map.getOrDefault("tier", "easy"));
            String title = String.valueOf(map.getOrDefault("title", "Задание " + idx));
            Material mat = Material.matchMaterial(String.valueOf(map.getOrDefault("material", "STONE")));
            if (mat == null) mat = Material.STONE;
            int amount = Integer.parseInt(String.valueOf(map.getOrDefault("amount", 1)));
            String desc = String.valueOf(map.getOrDefault("description", "Принеси " + amount + "x " + mat.name()));
            String rewardText = String.valueOf(map.getOrDefault("reward-text", "Награда"));

            List<String> cmds = new ArrayList<>();
            Object rc = map.get("rewards");
            if (rc instanceof List) {
                for (Object c : (List<?>) rc) cmds.add(String.valueOf(c));
            }

            quests.add(new Quest(idx, tier, title, mat, amount, desc, rewardText, cmds));
            idx++;
        }
    }

    public List<Quest> getQuests() {
        return quests;
    }
}
