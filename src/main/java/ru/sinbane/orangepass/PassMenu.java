package ru.sinbane.orangepass;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.List;

public class PassMenu implements Listener {
    private final OrangePassPlugin plugin;
    public PassMenu(OrangePassPlugin plugin) { this.plugin = plugin; }

    public static void open(OrangePassPlugin plugin, Player player) {
        Inventory inv = Bukkit.createInventory(null, 54, Palette.TITLE);

        ItemStack bg = ItemUtil.item(Palette.BG_ORANGE, " ", null);
        ItemStack bgY = ItemUtil.item(Palette.BG_YELLOW, " ", null);
        for (int i = 0; i < 54; i++) inv.setItem(i, (i % 2 == 0) ? bg : bgY);

        List<Quest> quests = plugin.getQuestManager().getQuests();
        int stage = plugin.getDataStore().getStage(player.getUniqueId());

        for (int i = 0; i < Math.min(quests.size(), 40); i++) {
            Quest q = quests.get(i);
            int slot = 9 + i % 7 + (i / 7) * 9;
            if (slot >= 54) break;

            boolean done = i < stage;
            boolean current = i == stage;

            Material icon = done ? Palette.DONE : (current ? Palette.AVAILABLE : Palette.LOCK);
            String status = done ? "&aВыполнено" : (current ? "&eДоступно" : "&cЗакрыто");

            inv.setItem(slot, ItemUtil.item(
                    icon,
                    q.tierColor() + "&l#" + q.id + " &f" + q.title,
                    Arrays.asList(
                            "&7Сложность: " + q.tierColor() + q.tier,
                            "&7Задание: &f" + q.description,
                            "&7Награда: &f" + q.rewardText,
                            "&8",
                            "&7Статус: " + status,
                            current ? "&eНажми, чтобы сдать" : "&8—"
                    )
            ));
        }

        player.openInventory(inv);
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {
        if (!e.getView().getTitle().equals(Palette.TITLE)) return;
        e.setCancelled(true);
        if (!(e.getWhoClicked() instanceof Player)) return;
        Player p = (Player) e.getWhoClicked();
        int slot = e.getRawSlot();
        if (slot < 9 || slot >= 54) return;

        List<Quest> quests = plugin.getQuestManager().getQuests();
        int stage = plugin.getDataStore().getStage(p.getUniqueId());
        if (stage >= quests.size()) {
            p.sendMessage(Palette.PREFIX + Palette.color("&6Все задания выполнены!"));
            return;
        }

        Quest q = quests.get(stage);
        int expectedSlot = 9 + stage % 7 + (stage / 7) * 9;
        if (slot != expectedSlot) return;

        if (q.tier.equalsIgnoreCase("final") && plugin.getDataStore().isFinalClaimed(p.getUniqueId())) {
            p.sendMessage(Palette.PREFIX + Palette.color("&cФинальная награда уже получена."));
            return;
        }

        int have = countItem(p, q.material);
        if (have < q.amount) {
            p.sendMessage(Palette.PREFIX + Palette.color("&cНедостаточно ресурсов: нужно " + q.amount + "x " + q.material.name()));
            return;
        }

        removeItem(p, q.material, q.amount);

        for (String cmd : q.rewardCommands) {
            String c = cmd.replace("%player%", p.getName());
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), c);
        }

        if (q.tier.equalsIgnoreCase("final")) {
            plugin.getDataStore().setFinalClaimed(p.getUniqueId());
        }

        plugin.getDataStore().setStage(p.getUniqueId(), stage + 1);
        p.sendMessage(Palette.PREFIX + Palette.color(
                "&aЗадание #" + q.id + " выполнено! Получено: &f" + q.rewardText
        ));
        p.closeInventory();
    }

    private int countItem(Player p, Material mat) {
        int c = 0;
        for (ItemStack it : p.getInventory().getContents()) {
            if (it != null && it.getType() == mat) c += it.getAmount();
        }
        return c;
    }

    private void removeItem(Player p, Material mat, int amount) {
        int left = amount;
        ItemStack[] contents = p.getInventory().getContents();
        for (int i = 0; i < contents.length && left > 0; i++) {
            ItemStack it = contents[i];
            if (it != null && it.getType() == mat) {
                int take = Math.min(it.getAmount(), left);
                it.setAmount(it.getAmount() - take);
                left -= take;
                if (it.getAmount() <= 0) p.getInventory().setItem(i, null);
            }
        }
    }
}
