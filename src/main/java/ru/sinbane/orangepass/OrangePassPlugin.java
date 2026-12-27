package ru.sinbane.orangepass;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public class OrangePassPlugin extends JavaPlugin {
    private static OrangePassPlugin instance;
    private QuestManager questManager;
    private DataStore dataStore;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        questManager = new QuestManager();
        questManager.load(this);
        dataStore = new DataStore(this);

        PluginCommand cmd = getCommand("opass");
        if (cmd != null) cmd.setExecutor(new PassCommand(this));

        getServer().getPluginManager().registerEvents(new PassMenu(this), this);
        getLogger().info("OrangePass запущен. Заданий: " + questManager.getQuests().size());
    }

    public static OrangePassPlugin getInstance() { return instance; }
    public QuestManager getQuestManager() { return questManager; }
    public DataStore getDataStore() { return dataStore; }

    public void reloadAll() {
        reloadConfig();
        questManager.load(this);
    }
}
