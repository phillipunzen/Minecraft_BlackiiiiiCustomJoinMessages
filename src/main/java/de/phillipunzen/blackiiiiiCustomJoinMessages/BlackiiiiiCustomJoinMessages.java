package de.phillipunzen.blackiiiiiCustomJoinMessages;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public final class BlackiiiiiCustomJoinMessages extends JavaPlugin implements CommandExecutor, TabCompleter {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        // Listener registrieren
        Bukkit.getPluginManager().registerEvents(new JoinQuitListener(this), this);
        // Command registrieren (Name wie in plugin.yml)
        if (getCommand("bcjm") != null) {
            getCommand("bcjm").setExecutor(this);
            getCommand("bcjm").setTabCompleter(this);
        }
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public String getPrefix() {
        return color(getConfig().getString("prefix", "&8[&bBCJM&8] &r"));
    }

    public String color(String input) {
        if (input == null) return "";
        return ChatColor.translateAlternateColorCodes('&', input);
    }

    public String replaceCommonPlaceholders(String message, Player p) {
        return message
                .replace("%player%", p.getName())
                .replace("%displayname%", p.getDisplayName())
                .replace("%uuid%", p.getUniqueId().toString())
                .replace("%prefix%", getPrefix());
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("bcjm.reload")) {
                sender.sendMessage(getPrefix() + ChatColor.RED + "Keine Berechtigung.");
                return true;
            }
            reloadConfig();
            sender.sendMessage(getPrefix() + ChatColor.GREEN + "Config neu geladen.");
            return true;
        }
        sender.sendMessage(getPrefix() + ChatColor.YELLOW + "Verwendung: /" + label + " reload");
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
        if (args.length == 1) {
            List<String> list = new ArrayList<>();
            if ("reload".startsWith(args[0].toLowerCase())) list.add("reload");
            return list;
        }
        return new ArrayList<>();
    }
}
