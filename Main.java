package com.example.coldpickaxe;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Collections;
import java.util.List;

public final class Main extends JavaPlugin implements CommandExecutor, TabCompleter {

    @Override
    public void onEnable() {
        var cmd = getCommand("customitem");
        if (cmd != null) {
            cmd.setExecutor(this);
            cmd.setTabCompleter(this);
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can run this command.");
            return true;
        }

        if (args.length == 2 && args[0].equalsIgnoreCase("give")) {
            if (args[1].equalsIgnoreCase("cold_pickaxe")) {
                player.getInventory().addItem(createColdPickaxe());
                player.sendMessage(Component.text("Gave you a Cold Pickaxe!", NamedTextColor.AQUA));
                return true;
            } else {
                player.sendMessage(Component.text("Unknown item: " + args[1], NamedTextColor.RED));
                return true;
            }
        }

        player.sendMessage(Component.text("Usage: /customitem give <itemname>", NamedTextColor.RED));
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            return List.of("give");
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("give")) {
            return List.of("cold_pickaxe");
        }
        return Collections.emptyList();
    }

    private ItemStack createColdPickaxe() {
        ItemStack pickaxe = new ItemStack(Material.NETHERITE_PICKAXE);
        ItemMeta meta = pickaxe.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text("Cold Pickaxe", NamedTextColor.AQUA)
                    .decoration(TextDecoration.ITALIC, false));
            meta.setCustomModelData(1001);
            pickaxe.setItemMeta(meta);
        }
        return pickaxe;
    }
}
