package com.evandev.tiny_takeover_backport.mixin.client;

import com.evandev.tiny_takeover_backport.client.model.*;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CustomHeadLayer.class)
public class CustomHeadLayerMixin<T extends LivingEntity, M extends EntityModel<T> & HeadedModel> {

    @Unique
    private boolean tiny_takeover_backport$usesBabyModel(LivingEntity entity) {
        EntityModel<?> parentModel = ((CustomHeadLayer<?, ?>) (Object) this).getParentModel();
        return entity.isBaby() && (parentModel instanceof BabyZombieModel
                || parentModel instanceof BabyPiglinModel
                || parentModel instanceof BabyZombifiedPiglinModel
                || parentModel instanceof BabyDrownedModel
                || parentModel instanceof BabyZombieVillagerModel);
    }

    @WrapOperation(
            method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isBaby()Z")
    )
    private boolean skipOldBabyHeadOffset(LivingEntity entity, Operation<Boolean> original) {
        return original.call(entity) && !this.tiny_takeover_backport$usesBabyModel(entity);
    }

    @WrapOperation(
            method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/geom/ModelPart;translateAndRotate(Lcom/mojang/blaze3d/vertex/PoseStack;)V")
    )
    private void scaleToBabyHead(ModelPart head, PoseStack poseStack, Operation<Void> original, @Local(argsOnly = true) LivingEntity entity) {
        original.call(head, poseStack);
        if (this.tiny_takeover_backport$usesBabyModel(entity)) {
            poseStack.scale(0.75F, 0.75F, 0.75F);
        }
    }
}
