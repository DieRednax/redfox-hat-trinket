package com.redfox.rht;

import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

public final class ModRegistries {
    public static final ResourceKey<Registry<SlotModelList>> SLOT_MODELS =
            ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath("redfox-hat-trinket", "slot_models"));

    public static void init() {
        DynamicRegistries.registerSynced(SLOT_MODELS, SlotModelList.CODEC);
    }
}
