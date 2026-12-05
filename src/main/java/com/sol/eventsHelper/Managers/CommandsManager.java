package com.sol.eventsHelper.Managers;

import com.sol.eventsHelper.Commands.HardcoreCommand;
import com.sol.eventsHelper.EventsHelper;
import org.bukkit.Bukkit;

public class CommandsManager {
    public static void init(EventsHelper plugin) {
        Bukkit.getCommandMap().getKnownCommands()
                .keySet()
                .removeIf(key -> key.startsWith("eventshelper:"));
        plugin.getCommand("hardcore").setExecutor(new HardcoreCommand(plugin));
    }
}
