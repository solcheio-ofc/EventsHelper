package com.sol.eventsHelper.Managers;

import com.sol.eventsHelper.Commands.ChatCommand;
import com.sol.eventsHelper.Commands.HardcoreCommand;
import com.sol.eventsHelper.Commands.LockCommand;
import com.sol.eventsHelper.Commands.PlotArmorCommand;
import com.sol.eventsHelper.EventsHelper;
import org.bukkit.Bukkit;

public class CommandsManager {
    public static void init(EventsHelper plugin) {
        Bukkit.getCommandMap().getKnownCommands()
                .keySet()
                .removeIf(key -> key.startsWith("eventshelper:"));
        plugin.getCommand("hardcore").setExecutor(new HardcoreCommand(plugin));
        plugin.getCommand("plotarmor").setExecutor(new PlotArmorCommand());
        plugin.getCommand("lock").setExecutor(new LockCommand());
        plugin.getCommand("chat").setExecutor(new ChatCommand());
    }
}
