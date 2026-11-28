package com.sifong.sifongcraft.mixin;

import com.sifong.sifongcraft.SifongAudioClient;
import com.sifong.sifongcraft.SifongSpinManager;
import com.sifong.sifongcraft.SifongUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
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
        if (!client.world.isClient()) return;

        ClientPlayerEntity player = client.player;
        World world = client.world;

        for (Entity entity : world.getEntities()) {
            if (entity == player) continue;
            if (!SifongUtils.isStunnable(entity)) continue;
            if (entity.isRemoved()) continue;

            Vec3d diff = entity.getPos().subtract(player.getPos());
            boolean inRange = diff.squaredLength() <= 9.0;

            if (inRange && !SifongSpinManager.isStuned(entity)) {
                SifongSpinManager.enterStun(entity);
                String track = SifongUtils.getTrackFor(entity);
                Identifier soundId = Identifier.of("sifongcraft", track);
                SoundEvent se = SoundEvent.create(
                        soundId,
                        Text.of(track),
                        1.0f,
                        true,
                        0,
                        false,
                        1.0f
                );
                SifongSpinManager.setPlayingSong(entity, se);
                SifongAudioClient.playSong(se, entity.getPos());
            } else if (!inRange && SifongSpinManager.isStuned(entity)) {
                SifongSpinManager.exitStun(entity);
            }
        }
    }
}
