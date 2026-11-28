package com.sifong.sifongcraft.mixin;

import com.sifong.sifongcraft.SifongSpinManager;
import com.sifong.sifongcraft.SifongUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.entity.Entity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.client.sound.SoundInstance.AttenuationType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void sifong_clientTick(CallbackInfo ci) {
        MinecraftClient client = (MinecraftClient) (Object) this;
        if (client.player == null || client.world == null) return;

        ClientPlayerEntity player = client.player;
        SoundManager sm = client.getSoundManager();

        for (Entity entity : client.world.getEntities()) {
            if (entity == player) continue;
            if (!SifongUtils.isStunnable(entity)) continue;
            if (entity.isRemoved()) continue;

            Vec3d diff = entity.getPos().subtract(player.getPos());
            boolean inRange = diff.lengthSquared() <= 9.0;

            if (inRange && !SifongSpinManager.isStunned(entity)) {
                SifongSpinManager.enterStun(entity);
                String track = SifongUtils.getTrackFor(entity);
                Identifier soundId = Identifier.of("sifongcraft", track);
                PositionedSoundInstance si = new PositionedSoundInstance(
                        soundId,
                        SoundCategory.MASTER,
                        1.0f,
                        1.0f,
                        Random.create(),
                        true,
                        0,
                        AttenuationType.LINEAR,
                        entity.getX(),
                        entity.getY(),
                        entity.getZ(),
                        false
                );
                sm.play(si);
                SifongSpinManager.registerSound(entity, si);
            } else if (!inRange && SifongSpinManager.isStunned(entity)) {
                SoundInstance playing = SifongSpinManager.getSound(entity);
                if (playing != null) {
                    sm.stop(playing);
                }
                SifongSpinManager.exitStun(entity);
            }
        }
    }
}
