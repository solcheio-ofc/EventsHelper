package com.sol.eventsHelper.Utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class MessageTemplates {
    public static void sendError(Player player, Component component) {
        player.sendMessage(component);
        player.playSound(player, Sound.ENTITY_VILLAGER_NO, 1f, 1f);
    }

    public static void sendError(Player player, String string) {
        sendError(player, Component.text(string, NamedTextColor.RED));
    }
}
