package com.lowping;

import java.lang.reflect.Method;
import java.util.UUID;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import com.mojang.blaze3d.platform.InputConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LowpingClient implements ClientModInitializer {
    public static final String MOD_ID = "lowping";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final KeyMapping CHECK_KEY = KeyMappingHelper.registerKeyMapping(
        new KeyMapping(
            "key.lowping.check_latency",
            InputConstants.Type.KEYSYM,
            InputConstants.KEY_P,
            KeyMapping.Category.MISC
        )
    );

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (CHECK_KEY.consumeClick()) {
                LocalPlayer player = client.player;
                if (player == null) {
                    LOGGER.info("Latency check requested outside a world.");
                    continue;
                }

                Integer ping = readPing(client);
                if (ping == null) {
                    player.sendSystemMessage(Component.literal(
                        "§bLowping §7» §cPing unavailable. Join a server and try again."
                    ));
                } else {
                    player.sendSystemMessage(Component.literal(
                        "§bLowping §7» §fServer ping: §a" + ping + " ms"
                        + " §8| §7This is a measurement only; it does not reduce server latency."
                    ));
                }
            }
        });

        LOGGER.info("Lowping loaded. Press P to check your server ping.");
    }

    /*
     * Keep this lookup reflective so small Minecraft networking API name changes
     * do not make the mod fail to compile. It only reads the latency already
     * reported by the server's player-list entry; it sends no extra packets.
     */
    private static Integer readPing(Minecraft client) {
        try {
            Object connection = invokeNoArgs(client, "getConnection");
            Object user = invokeNoArgs(client, "getUser");
            Object profile = invokeNoArgs(user, "getProfileId");
            if (!(profile instanceof UUID uuid)) return null;

            Object entry = invokeOneArg(connection, "getPlayerInfo", uuid);
            if (entry == null) return null;

            Object latency = invokeNoArgs(entry, "getLatency");
            return latency instanceof Number number ? number.intValue() : null;
        } catch (ReflectiveOperationException | RuntimeException exception) {
            LOGGER.debug("Could not read server latency", exception);
            return null;
        }
    }

    private static Object invokeNoArgs(Object target, String name)
        throws ReflectiveOperationException {
        if (target == null) throw new NoSuchMethodException(name + " on null");
        Method method = target.getClass().getMethod(name);
        return method.invoke(target);
    }

    private static Object invokeOneArg(Object target, String name, Object argument)
        throws ReflectiveOperationException {
        if (target == null) throw new NoSuchMethodException(name + " on null");
        for (Method method : target.getClass().getMethods()) {
            if (method.getName().equals(name)
                && method.getParameterCount() == 1
                && method.getParameterTypes()[0].isAssignableFrom(argument.getClass())) {
                return method.invoke(target, argument);
            }
        }
        throw new NoSuchMethodException(name);
    }
}
