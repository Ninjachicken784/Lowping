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

    private static final KeyMapping TOGGLE_PERFORMANCE = KeyMappingHelper.registerKeyMapping(
        new KeyMapping(
            "key.lowping.toggle_performance",
            InputConstants.Type.KEYSYM,
            InputConstants.KEY_F8,
            CATEGORY
        )
    );

    private static boolean performanceMode;
    private static int previousRenderDistance;
    private static int previousSimulationDistance;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (CHECK_PING.consumeClick()) {
                showPing(client);
            }

            while (TOGGLE_PERFORMANCE.consumeClick()) {
                togglePerformanceMode(client);
            }
        });

        LOGGER.info("Lowping loaded. P checks server ping; F8 toggles performance mode.");
    }

    private static void showPing(Minecraft client) {
        if (client.player == null) {
            LOGGER.info("Ping check requested outside a world.");
            return;
        }

        var connection = client.getConnection();
        var info = connection == null ? null : connection.getPlayerInfo(client.player.getUUID());
        if (info == null) {
            client.player.sendSystemMessage(Component.literal(
                "§bLowping §7» §cServer ping is not available yet."
            ));
            return;
        }

        client.player.sendSystemMessage(Component.literal(
            "§bLowping §7» §fServer ping: §a" + info.getLatency() + " ms"
        ));
    }

    private static void togglePerformanceMode(Minecraft client) {
        if (client.player == null) {
            LOGGER.info("Performance mode toggle requested outside a world.");
            return;
        }

        if (!performanceMode) {
            previousRenderDistance = client.options.renderDistance().get();
            previousSimulationDistance = client.options.simulationDistance().get();

            // Only lower settings; never increase a user's existing distances.
            client.options.renderDistance().set(Math.min(previousRenderDistance, 8));
            client.options.simulationDistance().set(Math.min(previousSimulationDistance, 5));
            performanceMode = true;

            client.player.sendSystemMessage(Component.literal(
                "§bLowping §7» §aPerformance mode ON §7(Render: "
                    + client.options.renderDistance().get()
                    + ", Simulation: "
                    + client.options.simulationDistance().get()
                    + "). Press F8 to restore."
            ));
        } else {
            client.options.renderDistance().set(previousRenderDistance);
            client.options.simulationDistance().set(previousSimulationDistance);
            performanceMode = false;

            client.player.sendSystemMessage(Component.literal(
                "§bLowping §7» §ePerformance mode OFF §7(Your previous distances were restored)."
            ));
        }
    }
}
