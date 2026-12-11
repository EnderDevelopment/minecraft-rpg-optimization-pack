package com.enderdevelopment.lowendrpg;

import net.fabricmc.api.ModInitializer;

public class LowEndRpgMod implements ModInitializer {
    public static final String MOD_ID = "lowendrpg";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
    }
}
