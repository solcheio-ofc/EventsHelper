package com.sol.eventsHelper.Utils;

import com.sol.eventsHelper.EventsHelper;

public class ConfigFormatter {
    public static void format(EventsHelper plugin) {
        if (!plugin.getConfig().contains("hardcore")) plugin.getConfig().set("hardcore", false);
        if (!plugin.getConfig().contains("plotarmors")) plugin.getConfig().createSection("plotarmors");
        if (!plugin.getConfig().contains("locked")) plugin.getConfig().set("locked", false);
        if (!plugin.getConfig().contains("chat")) plugin.getConfig().set("chat", true);
        plugin.saveConfig();
    }
}
