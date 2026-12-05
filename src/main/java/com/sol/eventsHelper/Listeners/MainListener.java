package com.sol.eventsHelper.Listeners;

import com.sol.eventsHelper.EventsHelper;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.util.UUID;

public class MainListener implements Listener {

    private final EventsHelper plugin;

    public MainListener(EventsHelper plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        String name = player.getName();
        UUID uuid = player.getUniqueId();
        if (plugin.nameCache.containsKey(uuid)) plugin.nameCache.replace(uuid, name);
        else plugin.nameCache.put(uuid, name);
    }

}
