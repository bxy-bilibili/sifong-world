package com.sifong.sifongcraft;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.sound.SoundEvent;

public final class SifongSpinManager {

    private static final Map<Entity, Boolean> stunned = new HashMap<>();
    private static final Map<Entity, Float> spinSpeeds = new HashMap<>();

    private SifongSpinManager() {}

    public static void enterStun(Entity mob) {
        stunned.put(mob, true);
        spinSpeeds.put(mob, 10f);
    }

    public static void tickSpin(Entity mob) {
        if (!Boolean.TRUE.equals(stunned.get(mob))) return;
        float curYaw = mob.getYaw();
        float curSpeed = spinSpeeds.getOrDefault(mob, 10f);
        float newSpeed = curSpeed * 1.08f;
        if (newSpeed > 60f) newSpeed = 60f;
        float newYaw = curYaw + newSpeed;
        mob.setYaw(newYaw);
        if (mob instanceof LivingEntity living) {
            living.bodyYaw = newYaw;
        }
        spinSpeeds.put(mob, newSpeed);
    }

    public static void exitStun(Entity mob) {
        stunned.remove(mob);
        spinSpeeds.remove(mob);
    }

    public static boolean isStunned(Entity mob) {
        return Boolean.TRUE.equals(stunned.get(mob));
    }
}
