package com.sol.eventsHelper.Managers;

import com.sol.eventsHelper.EventsHelper;

public class PluginManager {
    public static EventsHelper plugin;
    public static void init(EventsHelper plugin1) {
        plugin = plugin1;
    }
}
