package de.phillipunzen.blackiiiiiCustomJoinMessages;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.entity.Player;

public class JoinQuitListener implements Listener {
    private final BlackiiiiiCustomJoinMessages plugin;

    public JoinQuitListener(BlackiiiiiCustomJoinMessages plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player p = event.getPlayer();
        FileConfiguration cfg = plugin.getConfig();
        // Standard Join-Message unterdrücken
        event.setJoinMessage(null);

        boolean firstJoin = !p.hasPlayedBefore();
        String path = firstJoin ? "first-join-message" : "join-message";
        String msg = cfg.getString(path, firstJoin ? "&a%player% hat den Server zum ersten Mal betreten!" : "&a%player% hat den Server betreten.");
        if (msg != null && !msg.isEmpty()) {
            msg = plugin.replaceCommonPlaceholders(msg, p);
            Bukkit.getServer().broadcastMessage(plugin.color(msg));
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Player p = event.getPlayer();
        FileConfiguration cfg = plugin.getConfig();
        // Standard Quit-Message unterdrücken (falls gewünscht)
        if (cfg.getBoolean("disable-default-quit", true)) {
            event.setQuitMessage(null);
        }
        String msg = cfg.getString("quit-message", "&c%player% hat den Server verlassen.");
        if (msg != null && !msg.isEmpty()) {
            msg = plugin.replaceCommonPlaceholders(msg, p);
            Bukkit.getServer().broadcastMessage(plugin.color(msg));
        }
    }
}

