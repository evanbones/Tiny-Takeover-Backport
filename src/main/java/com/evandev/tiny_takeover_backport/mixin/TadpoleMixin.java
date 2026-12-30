package com.evandev.tiny_takeover_backport.mixin;

import com.evandev.tiny_takeover_backport.entity.AgeLockable;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.animal.frog.Tadpole;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Tadpole.class)
public abstract class TadpoleMixin {

    @WrapOperation(method = "aiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/frog/Tadpole;setAge(I)V"))
    private void tiny_takeover_backport$onlyGrowIfNotAgeLocked(Tadpole instance, int age, Operation<Void> original) {
        if (!((AgeLockable) this).tiny_takeover_backport$isAgeLocked()) {
            original.call(instance, age);
        }
    }

    @ModifyExpressionValue(method = "mobInteract", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/frog/Tadpole;isFood(Lnet/minecraft/world/item/ItemStack;)Z"))
    private boolean tiny_takeover_backport$onlyFeedIfNotAgeLocked(boolean isFood) {
        return isFood && !((AgeLockable) this).tiny_takeover_backport$isAgeLocked();
    }
}
