package com.sifong.sifongcraft;

import java.util.HashMap;
import java.util.Map;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SifongCraft implements ModInitializer {

    public static final String MOD_ID = "sifongcraft";
    private static final Logger LOGGER = LoggerFactory.getLogger("SifongCraft");
    private static final Map<ServerPlayerEntity, String> playing = new HashMap<>();

    @Override
    public void onInitialize() {
        ServerTickEvents.END_SERVER_TICK.register(this::onServerTick);
        LOGGER.info("SifongCraft loaded");
    }

    private void onServerTick(MinecraftServer server) {
        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            boolean anyInRange = false;

            for (Entity entity : player.getServerWorld().getEntities()) {
                if (!SifongUtils.isStunnable(entity)) continue;
                if (entity.isRemoved()) continue;
                Vec3d diff = entity.getPos().subtract(player.getPos());
                if (diff.lengthSquared() <= 9.0) {
                    anyInRange = true;
                    break;
                }
            }

            if (anyInRange && !playing.containsKey(player)) {
                String track = SifongUtils.getRandomTrack();
                String cmd = "playsound sifongcraft:" + track + " master @a";
                server.getCommandManager().execute(
                        new ServerCommandSource(
                                server,
                                player.getPos(),
                                player.getRotationClient(),
                                player.getServerWorld(),
                                4,
                                player.getName().getString(),
                                player.getDisplayName(),
                                player.getServer(),
                                player
                        ),
                        cmd
                );
                playing.put(player, track);
                LOGGER.info("SifongCraft playsound: " + cmd);
            } else if (!anyInRange && playing.containsKey(player)) {
                String track = playing.remove(player);
                String cmd = "stopsound @a sifongcraft:" + track;
                server.getCommandManager().execute(
                        new ServerCommandSource(
                                server,
                                player.getPos(),
                                player.getRotationClient(),
                                player.getServerWorld(),
                                4,
                                player.getName().getString(),
                                player.getDisplayName(),
                                player.getServer(),
                                player
                        ),
                        cmd
                );
                LOGGER.info("SifongCraft stopsound: " + cmd);
            }
        }
    }
}
