package com.sol.eventsHelper.Listeners;

import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerJoinGame;
import com.sol.eventsHelper.EventsHelper;

public class CustomPacketsListener implements PacketListener {

    private final EventsHelper plugin;

    public CustomPacketsListener(EventsHelper plugin) {
        this.plugin = plugin;
    }

    @Override
    public void onPacketReceive(PacketReceiveEvent event) {

    }

    @Override
    public void onPacketSend(PacketSendEvent event) {
        if (event.getPacketType() == PacketType.Play.Server.JOIN_GAME) {
            WrapperPlayServerJoinGame packet = new WrapperPlayServerJoinGame(event);
            boolean hardcore = plugin.getConfig().getBoolean("hardcore");
            if (!plugin.getConfig().contains("hardcore")) hardcore = false;
            packet.setHardcore(hardcore);
        }
    }

}
