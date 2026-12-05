package com.azzurone.forge;

import com.azzurone.forge.registry.ModBlocks;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AzzuronesForge implements ModInitializer {
    public static final String MOD_ID = "azzurones_forge";
    public static final Logger LOGGER = LoggerFactory.getLogger("Azzurone's Forge");

    @Override
    public void onInitialize() {
        ModBlocks.initialize();
        LOGGER.info("Azzurone's Forge initialized.");
    }
}
