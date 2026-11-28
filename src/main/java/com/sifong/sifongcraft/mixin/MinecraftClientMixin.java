package com.sifong.sifongcraft.mixin;

import com.sifong.sifongcraft.SifongSpinManager;
import com.sifong.sifongcraft.SifongUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void sifong_clientTick(CallbackInfo ci) {
        MinecraftClient client = (MinecraftClient) (Object) this;
        if (client.player == null || client.world == null) return;

        ClientPlayerEntity player = client.player;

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
                SoundEvent se = new SoundEvent(soundId, Optional.empty());
                client.world.playSound(
                        null,
                        entity.getX(),
                        entity.getY(),
                        entity.getZ(),
                        se,
                        SoundCategory.MASTER,
                        1.0f,
                        1.0f
                );
            } else if (!inRange && SifongSpinManager.isStunned(entity)) {
                SifongSpinManager.exitStun(entity);
            }
        }
    }
}
