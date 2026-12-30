package com.evandev.tiny_takeover_backport.mixin;

import com.evandev.tiny_takeover_backport.entity.AgeLockable;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.animal.horse.Llama;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({AbstractHorse.class, Llama.class, Camel.class})
public abstract class HorseFeedingMixin {

    @ModifyExpressionValue(method = "handleEating", at = {
            @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/horse/AbstractHorse;isBaby()Z"),
            @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/horse/Llama;isBaby()Z"),
            @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/camel/Camel;isBaby()Z")
    })
    private boolean tiny_takeover_backport$onlyGrowIfCanAgeUp(boolean isBaby) {
        return isBaby && !((AgeLockable) this).tiny_takeover_backport$isAgeLocked();
    }
}
