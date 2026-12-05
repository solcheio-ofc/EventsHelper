package com.sol.eventsHelper.Commands;

import com.sol.eventsHelper.EventsHelper;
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

public class HardcoreCommand implements CommandExecutor, TabCompleter {

    private final EventsHelper plugin;

    public HardcoreCommand(EventsHelper plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] args) {
        if (sender instanceof Player player) {
            if (!player.isOp()) {
                MessageTemplates.sendError(player, "You do not have permission to use this command.");
                return true;
            }
            plugin.getConfig().set("hardcore", !plugin.getConfig().getBoolean("hardcore"));
            plugin.saveConfig();
            Bukkit.getOnlinePlayers().forEach(on -> on.kick(
                    Component.text("Hardcore is now "+(plugin.getConfig().getBoolean("hardcore")?"enabled":"disabled")+"(rejoin)", NamedTextColor.YELLOW)
            ));
        }
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        return List.of();
    }

}
