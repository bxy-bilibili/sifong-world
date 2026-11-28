package com.sifong.sifongcraft.mixin;

import com.sifong.sifongcraft.SifongSpinManager;
import com.sifong.sifongcraft.SifongUtils;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void sifong_preTick(CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (!SifongUtils.isStunnable(self)) return;
        if (self.isRemoved()) return;
        if (SifongSpinManager.isStunned(self)) {
            self.setVelocity(0, 0, 0);
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void sifong_postTick(CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (!SifongUtils.isStunnable(self)) return;
        if (self.isRemoved()) return;
        if (SifongSpinManager.isStunned(self)) {
            SifongSpinManager.tickSpin(self);
        }
    }
}
