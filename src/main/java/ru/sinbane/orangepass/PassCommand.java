package ru.sinbane.orangepass;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class PassCommand implements CommandExecutor {
    private final OrangePassPlugin plugin;
    public PassCommand(OrangePassPlugin plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("orangepass.admin")) {
                sender.sendMessage(Palette.PREFIX + Palette.color("&cНет прав."));
                return true;
            }
            plugin.reloadAll();
            sender.sendMessage(Palette.PREFIX + Palette.color("&aКонфиг перезагружен."));
            return true;
        }
        if (!(sender instanceof Player)) {
            sender.sendMessage("Только для игроков.");
            return true;
        }
        PassMenu.open(plugin, (Player) sender);
        return true;
    }
}
