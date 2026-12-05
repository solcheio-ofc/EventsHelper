package com.sol.eventsHelper;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sol.eventsHelper.Listeners.CustomPacketsListener;
import com.sol.eventsHelper.Listeners.MainListener;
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
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class EventsHelper extends JavaPlugin {

    public CustomPacketsListener customPacketsListener = new CustomPacketsListener(this);

    public Map<UUID, String> nameCache = new HashMap<>();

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

        Bukkit.getPluginManager().registerEvents(new MainListener(this), this);

        PacketEvents.getAPI().init();

        this.installScheduledRestart();

        ConfigFormatter.format(this);
        PluginManager.init(this);
        CommandsManager.init(this);
    }

    @Override
    public void onDisable() {
        PacketEvents.getAPI().terminate();
    }

    public String getPlayerNameFromMojang(String uuid) {
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://sessionserver.mojang.com/session/minecraft/profile/" + uuid))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
                String name = json.get("name").getAsString();
                if (nameCache.containsKey(UUID.fromString(uuid))) nameCache.replace(UUID.fromString(uuid), name);
                else nameCache.put(UUID.fromString(uuid), name);
                return name;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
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
