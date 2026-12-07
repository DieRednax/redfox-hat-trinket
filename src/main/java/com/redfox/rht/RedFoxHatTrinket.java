package com.redfox.rht;

import net.fabricmc.api.ModInitializer;

public class RedFoxHatTrinket implements ModInitializer {

    @Override
    public void onInitialize() {
        ModRegistries.init();
        SlotGate.init();
    }
}
