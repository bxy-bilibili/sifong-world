package com.sifong.sifongcraft;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SifongCraft implements ModInitializer {

    public static final String MOD_ID = "sifongcraft";
    private static final Logger LOGGER = LoggerFactory.getLogger("SifongCraft");

    @Override
    public void onInitialize() {
        LOGGER.info("SifongCraft loaded");
    }
}
