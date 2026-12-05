package com.sol.eventsHelper.Commands;

import com.sol.eventsHelper.EventsHelper;
import com.sol.eventsHelper.Managers.PluginManager;
import com.sol.eventsHelper.Utils.MessageTemplates;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class LockCommand implements CommandExecutor, TabCompleter {
    private final EventsHelper plugin = PluginManager.plugin;

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        if (sender instanceof Player player) {
            if (!player.isOp()) {
                MessageTemplates.sendError(player, "You do not have permission to use this command.");
                return true;
            }
        }
        plugin.getConfig().set("locked", !plugin.getConfig().getBoolean("locked"));
        plugin.saveConfig();

        Bukkit.broadcast(
                Component.text("Server is now " + (plugin.getConfig().getBoolean("locked") ? "locked" : "unlocked") + ".", NamedTextColor.YELLOW)
        );
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        return List.of();
    }
}
