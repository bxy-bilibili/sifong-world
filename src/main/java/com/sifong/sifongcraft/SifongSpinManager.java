package com.sifong.sifongcraft;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.sound.SoundEvent;

public final class SifongSpinManager {

    private static final Map<Entity, Float> spinAngles = new HashMap<>();
    private static final Map<Entity, Float> spinSpeeds = new HashMap<>();
    private static final Map<Entity, Boolean> stuned = new HashMap<>();
    private static final Map<Entity, SoundEvent> playingSong = new HashMap<>();

    private SifongSpinManager() {}

    public static void enterStun(Entity mob) {
        stuned.put(mob, true);
        spinAngles.put(mob, mob.getYaw());
        spinSpeeds.put(mob, 10f);
        playingSong.remove(mob);
    }

    public static void tickSpin(Entity mob) {
        if (!Boolean.TRUE.equals(stuned.get(mob))) return;
        if (!(mob instanceof LivingEntity living)) return;

        float curYaw = living.getYaw();
        float curSpeed = spinSpeeds.getOrDefault(mob, 10f);
        float newSpeed = curSpeed * 1.06f;
        if (newSpeed > 60f) newSpeed = 60f;
        living.prevBodyYaw = curYaw;
        living.setYaw(curYaw + newSpeed);
        living.bodyYaw = living.getYaw();
        spinSpeeds.put(mob, newSpeed);
    }

    public static float getSpinAngle(Entity mob) {
        return spinAngles.getOrDefault(mob, 0f);
    }

    public static void exitStun(Entity mob) {
        stuned.remove(mob);
        spinAngles.remove(mob);
        spinSpeeds.remove(mob);
        playingSong.remove(mob);
    }

    public static SoundEvent getPlayingSong(Entity mob) {
        return playingSong.get(mob);
    }

    public static void setPlayingSong(Entity mob, SoundEvent se) {
        playingSong.put(mob, se);
    }

    public static boolean isStuned(Entity mob) {
        return Boolean.TRUE.equals(stuned.get(mob));
    }
}
