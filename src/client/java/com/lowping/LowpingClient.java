package com.lowping;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LowpingClient implements ClientModInitializer {
    public static final String MOD_ID = "lowping";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final KeyMapping.Category CATEGORY =
        KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "main"));

    private static final KeyMapping CHECK_PING = KeyMappingHelper.registerKeyMapping(
        new KeyMapping(
            "key.lowping.check_latency",
            InputConstants.Type.KEYSYM,
            InputConstants.KEY_P,
            CATEGORY
        )
    );

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (CHECK_PING.consumeClick()) {
                if (client.player == null) {
                    LOGGER.info("Ping check requested outside a world.");
                    continue;
                }

                var connection = client.getConnection();
                var info = connection == null ? null : connection.getPlayerInfo(client.player.getUUID());
                if (info == null) {
                    client.player.sendSystemMessage(Component.literal(
                        "§bLowping §7» §cServer ping is not available yet."
                    ));
                    continue;
                }

                int ping = info.getLatency();
                client.player.sendSystemMessage(Component.literal(
                    "§bLowping §7» §fServer ping: §a" + ping + " ms"
                ));
            }
        });

        LOGGER.info("Lowping loaded. Press P to display the server-reported ping.");
    }
}
