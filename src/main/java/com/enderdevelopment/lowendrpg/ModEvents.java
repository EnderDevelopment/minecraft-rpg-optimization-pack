package com.enderdevelopment.lowendrpg;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;

public final class ModEvents {
    private ModEvents() {
    }

    public static void init() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) ->
                handler.getPlayer().sendSystemMessage(Component.literal(
                        "Welcome, adventurer. Type /rpgguide to begin your low-end RPG journey."
                )));
    }
}
