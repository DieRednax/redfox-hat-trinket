package com.redfox.rht;

import dev.yumi.commons.TriState;
import eu.pb4.trinkets.api.DefaultTrinketSlots;
import eu.pb4.trinkets.api.event.TrinketSlotCompatibilityCallback;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.Set;

public final class SlotGate {
    private static final Set<String> GATED = Set.of(DefaultTrinketSlots.HEAD_HAT, DefaultTrinketSlots.HEAD_FACE);

    public static void init() {
        TrinketSlotCompatibilityCallback.EVENT.register((stack, slot, entity, def) -> {
            String id = slot.slotType().getId();
            if (!GATED.contains(id)) return TriState.DEFAULT;
            return allowed(stack, id, entity) ? TriState.TRUE : TriState.FALSE;
        });
    }

    private static boolean allowed(ItemStack stack, String slotId, LivingEntity entity) {
        Identifier model = stack.get(DataComponents.ITEM_MODEL);
        if (model == null) return false;
        return entity.level().registryAccess().lookup(ModRegistries.SLOT_MODELS)
                .map(l -> l.listElements().anyMatch(h ->
                        h.value().slot().equals(slotId) && h.value().itemModels().contains(model)))
                .orElse(false);
    }
}
