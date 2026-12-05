package com.sol.eventsHelper.Utils;

import com.sol.eventsHelper.EventsHelper;

public class ConfigFormatter {
    public static void format(EventsHelper plugin) {
        if (!plugin.getConfig().contains("hardcore")) plugin.getConfig().set("hardcore", false);
        if (!plugin.getConfig().contains("plotarmors")) plugin.getConfig().createSection("plotarmors");
        plugin.saveConfig();
    }
}
