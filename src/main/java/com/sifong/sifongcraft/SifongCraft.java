package com.sifong.sifongcraft;

import java.util.HashMap;
import java.util.Map;

import com.mojang.brigadier.ParseResults;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SifongCraft implements ModInitializer {

    public static final String MOD_ID = "sifongcraft";
    private static final Logger LOGGER = LoggerFactory.getLogger("SifongCraft");
    private static final Map<ServerPlayerEntity, Boolean> playing = new HashMap<>();

    @Override
    public void onInitialize() {
        ServerTickEvents.END_SERVER_TICK.register(this::onServerTick);
        LOGGER.info("SifongCraft loaded");
    }

    private void onServerTick(MinecraftServer server) {
        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            Entity triggerEntity = null;

            for (ServerWorld world : server.getWorlds()) {
                for (Entity e : world.iterateEntities()) {
                    if (e == player) continue;
                    if (!SifongUtils.isStunnable(e)) continue;
                    if (e.isRemoved()) continue;
                    Vec3d diff = e.getPos().subtract(player.getPos());
                    if (diff.lengthSquared() <= 9.0) {
                        triggerEntity = e;
                        break;
                    }
                }
                if (triggerEntity != null) break;
            }

            boolean wasPlaying = playing.containsKey(player);

            if (triggerEntity != null && !wasPlaying) {
                String track = SifongUtils.getTrackFor(triggerEntity);
                String cmd = "playsound sifongcraft:" + track + " master @s";
                ParseResults<ServerCommandSource> parse =
                        server.getCommandManager().getDispatcher().parse(cmd, player.getCommandSource());
                server.getCommandManager().execute(parse, cmd);
                playing.put(player, true);
                LOGGER.info("SifongCraft playsound: " + cmd);
            } else if (triggerEntity == null && wasPlaying) {
                String cmd = "stopsound @a";
                ParseResults<ServerCommandSource> parse =
                        server.getCommandManager().getDispatcher().parse(cmd, player.getCommandSource());
                server.getCommandManager().execute(parse, cmd);
                playing.remove(player);
                LOGGER.info("SifongCraft stopsound: " + cmd);
            }
        }
    }
}
