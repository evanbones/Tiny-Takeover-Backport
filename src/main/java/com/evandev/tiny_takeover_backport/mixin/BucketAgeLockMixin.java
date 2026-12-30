package com.evandev.tiny_takeover_backport.mixin;

import com.evandev.tiny_takeover_backport.entity.AgeLockable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.item.ItemStack;
//? if >=1.21 {
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CustomData;
//?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Axolotl.class, Tadpole.class})
public abstract class BucketAgeLockMixin {

    @Inject(method = "saveToBucketTag", at = @At("TAIL"))
    private void tiny_takeover_backport$saveAgeLocked(ItemStack stack, CallbackInfo ci) {
        boolean ageLocked = ((AgeLockable) this).tiny_takeover_backport$isAgeLocked();
        //? if >=1.21 {
        CustomData.update(DataComponents.BUCKET_ENTITY_DATA, stack, tag -> tag.putBoolean("AgeLocked", ageLocked));
        //?} else
        //stack.getOrCreateTag().putBoolean("AgeLocked", ageLocked);
    }

    @Inject(method = "loadFromBucketTag", at = @At("TAIL"))
    private void tiny_takeover_backport$loadAgeLocked(CompoundTag tag, CallbackInfo ci) {
        ((AgeLockable) this).tiny_takeover_backport$setAgeLocked(tag.getBoolean("AgeLocked"));
    }
}
