package com.evandev.tiny_takeover_backport.mixin;

import net.minecraft.world.entity.animal.horse.AbstractHorse;
import org.spongepowered.asm.mixin.Mixin;

//? if <1.21 {
/*import com.evandev.tiny_takeover_backport.entity.AgeLockable;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.injection.At;
*///?}

@Mixin(AbstractHorse.class)
public abstract class AbstractHorseMixin {
    //? if <1.21 {
    /*@WrapOperation(method = "fedFood", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;shrink(I)V"))
    private void tiny_takeover_backport$keepRefusedFood(ItemStack stack, int amount, Operation<Void> original, @Local boolean ateFood) {
        if (ateFood || !((AgeLockable) this).tiny_takeover_backport$isAgeLocked()) {
            original.call(stack, amount);
        }
    }
    *///?}
}
