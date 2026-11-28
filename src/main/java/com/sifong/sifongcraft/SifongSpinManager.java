package com.sifong.sifongcraft;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.client.sound.SoundInstance;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;

public final class SifongSpinManager {

    private static final Map<Entity, Boolean> stunned = new HashMap<>();
    private static final Map<Entity, Float> spinSpeeds = new HashMap<>();
    private static final Map<Entity, SoundInstance> playingSounds = new HashMap<>();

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

    public static void registerSound(Entity mob, SoundInstance instance) {
        playingSounds.put(mob, instance);
    }

    public static SoundInstance getSound(Entity mob) {
        return playingSounds.get(mob);
    }

    public static void exitStun(Entity mob) {
        stunned.remove(mob);
        spinSpeeds.remove(mob);
        playingSounds.remove(mob);
    }

    public static boolean isStunned(Entity mob) {
        return Boolean.TRUE.equals(stunned.get(mob));
    }
}
