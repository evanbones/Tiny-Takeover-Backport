package com.evandev.tiny_takeover_backport.client.model;

import net.minecraft.client.model.PiglinModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.world.entity.Mob;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class BabyZombifiedPiglinClothingModel<T extends Mob> extends BabyZombifiedPiglinModel<T> {

    public BabyZombifiedPiglinClothingModel(ModelPart root) {
        super(root);
        this.head.getChild("left_ear").visible = false;
        this.head.getChild("right_ear").visible = false;
    }

    public static LayerDefinition createClothingLayer() {
        return LayerDefinition.create(PiglinModel.createMesh(new CubeDeformation(0.25F)), 64, 64);
    }

    @Override
    public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        fit(this.head, 0.9F, 0.75F, 0.875F, 0.0F, 0.0F, 0.0F);
        fit(this.body, 0.75F, 5.0F / 12.0F, 0.75F, 0.0F, -3.0F, 0.5F);
        fit(this.rightArm, 0.5F, 5.0F / 12.0F, 0.75F, 0.5F, 5.0F / 6.0F, 0.0F);
        fit(this.leftArm, 0.5F, 5.0F / 12.0F, 0.75F, -0.5F, 5.0F / 6.0F, 0.0F);
        fit(this.rightLeg, 0.75F, 1.0F / 3.0F, 0.75F, 0.0F, 0.0F, 0.0F);
        fit(this.leftLeg, 0.75F, 1.0F / 3.0F, 0.75F, 0.0F, 0.0F, 0.0F);
        this.hat.copyFrom(this.head);
        this.jacket.copyFrom(this.body);
        this.rightSleeve.copyFrom(this.rightArm);
        this.leftSleeve.copyFrom(this.leftArm);
        this.rightPants.copyFrom(this.rightLeg);
        this.leftPants.copyFrom(this.leftLeg);
    }

    private static void fit(ModelPart part, float xScale, float yScale, float zScale, float dx, float dy, float dz) {
        Vector3f offset = new Vector3f(dx, dy, dz).rotate(new Quaternionf().rotationZYX(part.zRot, part.yRot, part.xRot));
        part.x += offset.x;
        part.y += offset.y;
        part.z += offset.z;
        part.xScale = xScale;
        part.yScale = yScale;
        part.zScale = zScale;
    }
}
