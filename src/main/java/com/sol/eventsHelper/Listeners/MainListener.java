package com.sol.eventsHelper.Listeners;

import com.sol.eventsHelper.EventsHelper;
import com.sol.eventsHelper.Utils.MessageTemplates;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerPreLoginEvent;

import java.util.UUID;

public class MainListener implements Listener {

    private final EventsHelper plugin;

    public MainListener(EventsHelper plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPreJoin(AsyncPlayerPreLoginEvent event) {
        boolean isOp = false;
        for (OfflinePlayer operator : Bukkit.getOperators()) {
            if (event.getUniqueId().equals(operator.getUniqueId())) isOp = true;
        }
        if (!isOp && plugin.getConfig().getBoolean("locked")) event.disallow(AsyncPlayerPreLoginEvent.Result.KICK_OTHER, Component.text("Server is closed.", NamedTextColor.YELLOW));
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        String name = player.getName();
        UUID uuid = player.getUniqueId();
        if (plugin.nameCache.containsKey(uuid)) plugin.nameCache.replace(uuid, name);
        else plugin.nameCache.put(uuid, name);
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        if (plugin.getConfig().contains("plotarmors."+uuid.toString())) {
            event.setCancelled(true);
            player.setHealth(0.1);
        };
    }

    @EventHandler
    public void onChat(AsyncChatEvent event) {
        Player player = event.getPlayer();
        if (!plugin.getConfig().getBoolean("chat") && !player.isOp()) {
            event.setCancelled(true);
            MessageTemplates.sendError(player, "Chat is disabled.");
        }
    }

}
