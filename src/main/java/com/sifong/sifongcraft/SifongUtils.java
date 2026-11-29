package com.sifong.sifongcraft;

import java.util.Random;

import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.BoggedEntity;
import net.minecraft.entity.mob.BlazeEntity;
import net.minecraft.entity.mob.BreezeEntity;
import net.minecraft.entity.mob.CaveSpiderEntity;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.DrownedEntity;
import net.minecraft.entity.mob.EvokerEntity;
import net.minecraft.entity.mob.GhastEntity;
import net.minecraft.entity.mob.HoglinEntity;
import net.minecraft.entity.mob.HuskEntity;
import net.minecraft.entity.mob.MagmaCubeEntity;
import net.minecraft.entity.mob.PhantomEntity;
import net.minecraft.entity.mob.PiglinEntity;
import net.minecraft.entity.mob.RavagerEntity;
import net.minecraft.entity.mob.ShulkerEntity;
import net.minecraft.entity.mob.SilverfishEntity;
import net.minecraft.entity.mob.SkeletonEntity;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.entity.mob.StrayEntity;
import net.minecraft.entity.mob.VexEntity;
import net.minecraft.entity.mob.VindicatorEntity;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.entity.mob.WitchEntity;
import net.minecraft.entity.mob.WitherSkeletonEntity;
import net.minecraft.entity.mob.ZombieVillagerEntity;
import net.minecraft.entity.mob.ZoglinEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.mob.ZombieHorseEntity;
import net.minecraft.entity.mob.ZombifiedPiglinEntity;
import net.minecraft.entity.passive.AllayEntity;
import net.minecraft.entity.passive.AxolotlEntity;
import net.minecraft.entity.passive.BatEntity;
import net.minecraft.entity.passive.BeeEntity;
import net.minecraft.entity.passive.ChickenEntity;
import net.minecraft.entity.passive.CodEntity;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.entity.passive.DolphinEntity;
import net.minecraft.entity.passive.FrogEntity;
import net.minecraft.entity.passive.GoatEntity;
import net.minecraft.entity.passive.HorseEntity;
import net.minecraft.entity.passive.MooshroomEntity;
import net.minecraft.entity.passive.MuleEntity;
import net.minecraft.entity.passive.OcelotEntity;
import net.minecraft.entity.passive.PandaEntity;
import net.minecraft.entity.passive.ParrotEntity;
import net.minecraft.entity.passive.PigEntity;
import net.minecraft.entity.passive.PufferfishEntity;
import net.minecraft.entity.passive.RabbitEntity;
import net.minecraft.entity.passive.SalmonEntity;
import net.minecraft.entity.passive.SheepEntity;
import net.minecraft.entity.passive.TadpoleEntity;
import net.minecraft.entity.passive.TurtleEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.entity.player.PlayerEntity;

public final class SifongUtils {

    private static final Random RANDOM = new Random();

    private SifongUtils() {}

    public static boolean isStunnable(Entity entity) {
        if (entity instanceof PlayerEntity) return false;

        if (entity instanceof AllayEntity) return true;
        if (entity instanceof ZombieVillagerEntity) return true;
        if (entity instanceof VillagerEntity) return true;
        if (entity instanceof ChickenEntity) return true;
        if (entity instanceof VexEntity) return true;
        if (entity instanceof MuleEntity) return true;
        if (entity instanceof OcelotEntity) return true;
        if (entity instanceof PandaEntity) return true;
        if (entity instanceof ParrotEntity) return true;
        if (entity instanceof RabbitEntity) return true;
        if (entity instanceof SheepEntity) return true;
        if (entity instanceof TurtleEntity) return true;
        if (entity instanceof WolfEntity) return true;
        if (entity instanceof FrogEntity) return true;
        if (entity instanceof AxolotlEntity) return true;
        if (entity instanceof MooshroomEntity) return true;
        if (entity instanceof BeeEntity) return true;
        if (entity instanceof DolphinEntity) return true;
        if (entity instanceof PigEntity) return true;
        if (entity instanceof CowEntity) return true;
        if (entity instanceof GoatEntity) return true;
        if (entity instanceof BatEntity) return true;
        if (entity instanceof SalmonEntity) return true;
        if (entity instanceof CodEntity) return true;
        if (entity instanceof PufferfishEntity) return true;
        if (entity instanceof TadpoleEntity) return true;
        if (entity instanceof HorseEntity) return true;
        if (entity instanceof ZombieHorseEntity) return true;
        if (entity instanceof CreeperEntity) return true;
        if (entity instanceof WitherSkeletonEntity) return true;
        if (entity instanceof PhantomEntity) return true;
        if (entity instanceof DrownedEntity) return true;
        if (entity instanceof WardenEntity) return true;
        if (entity instanceof BoggedEntity) return true;
        if (entity instanceof GhastEntity) return true;
        if (entity instanceof ZombieEntity) return true;
        if (entity instanceof MagmaCubeEntity) return true;
        if (entity instanceof EvokerEntity) return true;
        if (entity instanceof SkeletonEntity) return true;
        if (entity instanceof HoglinEntity) return true;
        if (entity instanceof BreezeEntity) return true;
        if (entity instanceof PiglinEntity) return true;
        if (entity instanceof VindicatorEntity) return true;
        if (entity instanceof SlimeEntity) return true;
        if (entity instanceof SpiderEntity) return true;
        if (entity instanceof WitchEntity) return true;
        if (entity instanceof CaveSpiderEntity) return true;
        if (entity instanceof BlazeEntity) return true;
        if (entity instanceof SilverfishEntity) return true;
        if (entity instanceof HuskEntity) return true;
        if (entity instanceof StrayEntity) return true;
        if (entity instanceof ShulkerEntity) return true;
        if (entity instanceof ZoglinEntity) return true;
        if (entity instanceof RavagerEntity) return true;

        return false;
    }

    public static String getTrackFor(Entity entity) {
        if (entity instanceof AllayEntity)
            return "xing_cha_hui";
        if (entity instanceof ZombieVillagerEntity || entity instanceof VillagerEntity)
            return pick("dongnan_kuxingshan", "jiangjieshi");
        if (entity instanceof ChickenEntity)
            return "zhi_yin_ni_tai_mei";
        if (entity instanceof VexEntity)
            return "yiguo_huangjia_kongjunqige";
        if (entity instanceof ZombifiedPiglinEntity)
            return "yihetuange";
        if (entity instanceof MuleEntity)
            return "pengyoudejiu";
        return pickRandom(new String[]{
            "sifong_song_1", "sifong_song_2", "sifong_song_3", "sifong_song_4"
        });
    }

    private static String pick(String a, String b) {
        return pickRandom(new String[]{a, b});
    }

    private static String pickRandom(String[] options) {
        return options[RANDOM.nextInt(options.length)];
    }

    private static final String[] ALL_TRACKS = {
        "xing_cha_hui", "dongnan_kuxingshan", "jiangjieshi",
        "zhi_yin_ni_tai_mei", "yiguo_huangjia_kongjunqige",
        "yihetuange", "pengyoudejiu",
        "sifong_song_1", "sifong_song_2", "sifong_song_3", "sifong_song_4"
    };

    public static String getRandomTrack() {
        return pickRandom(ALL_TRACKS);
    }
}
