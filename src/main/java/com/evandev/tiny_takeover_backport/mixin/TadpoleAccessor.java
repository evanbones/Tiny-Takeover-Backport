package com.evandev.tiny_takeover_backport.mixin;

import net.minecraft.world.entity.animal.frog.Tadpole;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Tadpole.class)
public interface TadpoleAccessor {

    @Invoker("setAge")
    void tiny_takeover_backport$setAge(int age);
}
