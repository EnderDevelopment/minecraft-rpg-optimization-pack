package com.enderdevelopment.lowendrpg;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("rpgguide").executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal(
                            "Low-End RPG: explore, gather resources, and use the Adventurer Token as your first quest keepsake."
                    ), false);
                    return Command.SINGLE_SUCCESS;
                })));
    }
}
