package com.redfox.rht;

import net.minecraft.world.entity.LivingEntity;

import java.util.function.Predicate;

public final class GazeFixHolder {
    public static Predicate<LivingEntity> vanilla = entity -> true;

    private GazeFixHolder() {

    }
}
