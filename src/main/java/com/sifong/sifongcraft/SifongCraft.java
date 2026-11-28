package com.sifong.sifongcraft;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SifongCraft implements ClientModInitializer {

    public static final String MOD_ID = "sifongcraft";
    private static final Logger LOGGER = LoggerFactory.getLogger("SifongCraft");

    @Override
    public void onInitializeClient() {
        LOGGER.info("SifongCraft 已加载 - 生物定住 & 司凤歌曲");
    }
}
