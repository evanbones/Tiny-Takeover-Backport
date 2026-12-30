package com.evandev.tiny_takeover_backport.mixin;

import com.evandev.tiny_takeover_backport.entity.AgeLockable;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.animal.horse.TraderLlama;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TraderLlama.class)
public abstract class TraderLlamaMixin {

    @ModifyReturnValue(method = "canDespawn", at = @At("RETURN"))
    private boolean tiny_takeover_backport$keepAgeLocked(boolean canDespawn) {
        return canDespawn && !((AgeLockable) this).tiny_takeover_backport$isAgeLocked();
    }
}
