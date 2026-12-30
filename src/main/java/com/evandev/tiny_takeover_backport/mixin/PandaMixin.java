package com.evandev.tiny_takeover_backport.mixin;

import com.evandev.tiny_takeover_backport.entity.AgeLockable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.animal.Panda;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Panda.class)
public abstract class PandaMixin {

    @Inject(method = "mobInteract", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Panda;isBaby()Z"), cancellable = true)
    private void tiny_takeover_backport$refuseFoodWhenAgeLocked(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        if (((Panda) (Object) this).isBaby() && ((AgeLockable) this).tiny_takeover_backport$isAgeLocked()) {
            cir.setReturnValue(InteractionResult.PASS);
        }
    }
}
