package com.sifong.sifongcraft;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.entity.Entity;
import net.minecraft.sound.SoundEvent;

public final class SifongSpinManager {

    private static final Map<Entity, Float> spinAngles = new HashMap<>();
    private static final Map<Entity, Float> spinSpeeds = new HashMap<>();
    private static final Map<Entity, Boolean> stuned = new HashMap<>();
    private static final Map<Entity, SoundEvent> playingSong = new HashMap<>();

    private SifongSpinManager() {}

    public static void enterStun(Entity mob) {
        stuned.put(mob, true);
        spinAngles.put(mob, 0f);
        spinSpeeds.put(mob, 0.1f);
        playingSong.remove(mob);
    }

    public static void tickSpin(Entity mob) {
        if (!Boolean.TRUE.equals(stuned.get(mob))) return;
        float curAngle = spinAngles.getOrDefault(mob, 0f);
        float curSpeed = spinSpeeds.getOrDefault(mob, 0.1f);
        float newSpeed = curSpeed * 1.05f;
        if (newSpeed > 1.5f) newSpeed = 1.5f;
        float newAngle = curAngle + newSpeed;
        if (newAngle > 2 * (float) Math.PI) newAngle -= 2 * (float) Math.PI;
        spinAngles.put(mob, newAngle);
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
