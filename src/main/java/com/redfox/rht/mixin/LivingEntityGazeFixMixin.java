package com.redfox.rht.mixin;

import com.redfox.rht.GazeFixHolder;
import eu.pb4.trinkets.api.TrinketsApi;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Predicate;

@Mixin(value = LivingEntity.class, priority = 1500)
public abstract class LivingEntityGazeFixMixin {
    @Shadow
    @Final
    @Mutable
    public static Predicate<LivingEntity> PLAYER_NOT_WEARING_DISGUISE_ITEM;

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void pumpkinTrinkets$fixGaze(CallbackInfo ci) {
        Predicate<LivingEntity> vanilla = GazeFixHolder.vanilla;
        PLAYER_NOT_WEARING_DISGUISE_ITEM = entity -> vanilla.test(entity)
                && !TrinketsApi.getAttachment(entity).isEquipped(ItemTags.GAZE_DISGUISE_EQUIPMENT, true);
    }
}
