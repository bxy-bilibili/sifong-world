package com.sifong.sifongcraft.mixin;

import com.sifong.sifongcraft.SifongSpinManager;
import com.sifong.sifongcraft.SifongUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.entity.Entity;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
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
                SoundEvent se = Registries.SOUND_EVENT.get(soundId);
                if (se != null) {
                    PositionedSoundInstance si = new PositionedSoundInstance(
                            se,
                            SoundCategory.MASTER,
                            1.0f,
                            1.0f,
                            net.minecraft.util.math.random.Random.create(),
                            entity.getX(),
                            entity.getY(),
                            entity.getZ()
                    );
                    sm.play(si);
                    SifongSpinManager.registerSound(entity, si);
                }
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
