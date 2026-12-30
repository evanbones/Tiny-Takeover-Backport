package com.evandev.tiny_takeover_backport.mixin;

import com.evandev.tiny_takeover_backport.entity.AgeLockable;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

//? if >=1.21 {
@Mixin(BeehiveBlockEntity.Occupant.class)
//?} else
//@Mixin(BeehiveBlockEntity.class)
public abstract class BeehiveBlockEntityMixin {

    @WrapOperation(method = "setBeeReleaseData", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Bee;setAge(I)V"))
    private static void tiny_takeover_backport$onlyAgeIfNotAgeLocked(Bee bee, int age, Operation<Void> original) {
        if (!((AgeLockable) bee).tiny_takeover_backport$isAgeLocked()) {
            original.call(bee, age);
        }
    }
}
