package com.lowping;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LowpingClient implements ClientModInitializer {
    public static final String MOD_ID = "lowping";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Lowping initialized. Client-side responsiveness tools are starting up.");
    }
}
