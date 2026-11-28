package com.sifong.sifongcraft;

import java.util.Optional;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.Vec3d;

public final class SifongAudioClient {

    private SifongAudioClient() {}

    public static void playSong(SoundEvent se, Vec3d pos) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null) return;
        SoundManager sm = client.getSoundManager();
        if (sm == null) return;

        PositionedSoundInstance si = new PositionedSoundInstance(
                se,
                SoundCategory.MASTER,
                1.0f,
                1.0f,
                net.minecraft.util.math.random.Random.create(),
                pos.x,
                pos.y,
                pos.z
        );
        sm.play(si);
    }
}
