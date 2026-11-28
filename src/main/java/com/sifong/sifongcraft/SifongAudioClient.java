package com.sifong.sifongcraft;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.entity.Entity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.Vec3d;

public final class SifongAudioClient {

    private SifongAudioClient() {}

    public static void playSong(SoundEvent se, Vec3d pos) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null) return;
        SoundManager sm = client.getSoundManager();
        if (sm == null) return;

        SoundInstance.Category category = SoundInstance.Category.MASTER;
        PositionedSoundInstance si = new PositionedSoundInstance(
                se,
                true,
                1.0f,
                1.0f,
                0,
                category,
                pos.x,
                pos.y,
                pos.z,
                -1
        );
        sm.play(si);
    }
}
