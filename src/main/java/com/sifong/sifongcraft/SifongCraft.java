package com.sifong.sifongcraft;

import java.util.Optional;

import net.fabricmc.api.ModInitializer;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SifongCraft implements ModInitializer {

    public static final String MOD_ID = "sifongcraft";
    private static final Logger LOGGER = LoggerFactory.getLogger("SifongCraft");

    private static final String[] TRACKS = {
        "xing_cha_hui", "dongnan_kuxingshan", "jiangjieshi",
        "zhin_yin_ni_tai_mei", "yiguo_huangjia_kongjunqige",
        "yihetuange", "pengyoudejiu",
        "sifong_song_1", "sifong_song_2", "sifong_song_3", "sifong_song_4"
    };

    @Override
    public void onInitialize() {
        for (String track : TRACKS) {
            Identifier id = Identifier.of(MOD_ID, track);
            Registry.register(Registries.SOUND_EVENT, id, new SoundEvent(id, Optional.empty()));
        }
        LOGGER.info("SifongCraft registered " + TRACKS.length + " sounds");
    }
}
