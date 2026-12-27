package ru.sinbane.orangepass;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class DataStore {
    private final File file;
    private final FileConfiguration data;

    public DataStore(OrangePassPlugin plugin) {
        file = new File(plugin.getDataFolder(), "data.yml");
        if (!file.exists()) {
            plugin.getDataFolder().mkdirs();
            try { file.createNewFile(); } catch (IOException ignored) {}
        }
        data = YamlConfiguration.loadConfiguration(file);
    }

    public int getStage(UUID uuid) {
        return data.getInt("players." + uuid + ".stage", 0);
    }

    public void setStage(UUID uuid, int stage) {
        data.set("players." + uuid + ".stage", stage);
        save();
    }

    public boolean isFinalClaimed(UUID uuid) {
        return data.getBoolean("players." + uuid + ".finalClaimed", false);
    }

    public void setFinalClaimed(UUID uuid) {
        data.set("players." + uuid + ".finalClaimed", true);
        save();
    }

    public void save() {
        try { data.save(file); } catch (IOException ignored) {}
    }
}
