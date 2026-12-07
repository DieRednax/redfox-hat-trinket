package com.redfox.rht.mixin;

import com.redfox.rht.GazeFixHolder;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Predicate;

@Mixin(value = LivingEntity.class, priority = 500)
public abstract class LivingEntityCaptureMixin {
    @Shadow
    @Final
    public static Predicate<LivingEntity> PLAYER_NOT_WEARING_DISGUISE_ITEM;

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void pumpkinTrinkets$captureVanillaGaze(CallbackInfo ci) {
        GazeFixHolder.vanilla = PLAYER_NOT_WEARING_DISGUISE_ITEM;
    }
}
