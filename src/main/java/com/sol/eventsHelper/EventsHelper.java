package com.sol.eventsHelper;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import com.sol.eventsHelper.Listeners.CustomPacketsListener;
import com.sol.eventsHelper.Managers.CommandsManager;
import com.sol.eventsHelper.Managers.PluginManager;
import com.sol.eventsHelper.Utils.ConfigFormatter;
import io.github.retrooper.packetevents.factory.spigot.SpigotPacketEventsBuilder;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public final class EventsHelper extends JavaPlugin {

    public CustomPacketsListener customPacketsListener = new CustomPacketsListener(this);

    @Override
    public void onLoad() {
        PacketEvents.setAPI(SpigotPacketEventsBuilder.build(this));
        PacketEvents.getAPI().getEventManager().registerListener(customPacketsListener, PacketListenerPriority.HIGH);
        PacketEvents.getAPI().load();
    }

    @Override
    public void onEnable() {
        getConfig().options().copyDefaults(true);
        saveDefaultConfig();

        PacketEvents.getAPI().init();

        this.installScheduledRestart();

        ConfigFormatter.format(this);
        CommandsManager.init(this);
        PluginManager.init(this);
    }

    @Override
    public void onDisable() {
        PacketEvents.getAPI().terminate();
    }

    private void installScheduledRestart() {
        File dir = getDataFolder().getParentFile();
        File target = new File(dir, "ScheduledRestart.jar");

        Bukkit.getLogger().warning("Checking for ScheduledRestart");

        if (Bukkit.getPluginManager().getPlugin("ScheduledRestart") == null) {
            try (InputStream is = getResource("ScheduledRestart.jar")) {
                if (is != null) {
                    Files.copy(is, target.toPath(), StandardCopyOption.REPLACE_EXISTING);
                    Plugin plugin = Bukkit.getPluginManager().loadPlugin(target);
                    if (plugin != null) Bukkit.getPluginManager().enablePlugin(plugin);
                }
            } catch (Exception e) {
                getLogger().severe("Couldn't install ScheduledRestart: "+e.getMessage());
            }
        }
    }

}
