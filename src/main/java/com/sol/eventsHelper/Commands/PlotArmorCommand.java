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

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PlotArmorCommand implements CommandExecutor, TabCompleter {

    private final EventsHelper plugin = PluginManager.plugin;

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] args) {
        if (sender instanceof Player player) {
            if (!player.isOp()) {
                MessageTemplates.sendError(player, "You do not have permission to use this command.");
                return true;
            }
        }
        if (args.length >= 1) {
            String targetName = args[0];
            Player target = Bukkit.getPlayer(targetName);
            if (target == null) {
                if (sender instanceof Player player) MessageTemplates.sendError(player, "Couldn't find player.");
                return true;
            }
            UUID uuid = target.getUniqueId();
            if (plugin.getConfig().contains("plotarmors."+uuid.toString())) plugin.getConfig().set("plotarmors."+uuid.toString(), null);
            else plugin.getConfig().createSection("plotarmors."+uuid.toString());
            plugin.saveConfig();

            if (plugin.getConfig().contains("plotarmors."+uuid.toString())) {
                sender.sendMessage(
                        Component.text("Added plot armor to: "+target.getName(), NamedTextColor.YELLOW)
                );
            } else {
                sender.sendMessage(
                        Component.text("Removed plot armor from: "+target.getName(), NamedTextColor.YELLOW)
                );
            }
        } else {
            sender.sendMessage(
                    Component.text("Showing plot armors...")
                            .color(NamedTextColor.YELLOW)
            );
            plugin.getConfig().getConfigurationSection("plotarmors").getKeys(false).forEach(key -> {
                sender.sendMessage(
                        Component.text(plugin.nameCache.containsKey(UUID.fromString(key))?plugin.nameCache.get(UUID.fromString(key)):plugin.getPlayerNameFromMojang(key)+" has plot armor.", NamedTextColor.YELLOW)
                );
            });
        }
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        List<String> players = new ArrayList<>();
        Bukkit.getOnlinePlayers().forEach(on -> players.add(on.getName()));
        return players;
    }
}
