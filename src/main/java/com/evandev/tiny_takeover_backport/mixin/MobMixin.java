package com.evandev.tiny_takeover_backport.mixin;

import com.evandev.tiny_takeover_backport.config.ModConfig;
import com.evandev.tiny_takeover_backport.entity.*;
import com.evandev.tiny_takeover_backport.registry.ModRegistry;
import com.evandev.tiny_takeover_backport.registry.ModTags;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Dolphin;
import net.minecraft.world.entity.animal.Panda;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Mob.class)
public abstract class MobMixin implements AgeLockable, SoundVariantHolder {

    @Unique
    private static final EntityDataAccessor<Boolean> tiny_takeover_backport$DATA_AGE_LOCKED =
            SynchedEntityData.defineId(Mob.class, EntityDataSerializers.BOOLEAN);
    @Unique
    private int tiny_takeover_backport$ageLockParticleTimer = 0;
    @Unique
    private int tiny_takeover_backport$age = 0;
    @Unique
    private String tiny_takeover_backport$soundVariant = null;

    @Override
    public boolean tiny_takeover_backport$isAgeLocked() {
        return ((Mob) (Object) this).getEntityData().get(tiny_takeover_backport$DATA_AGE_LOCKED);
    }

    @Override
    public void tiny_takeover_backport$setAgeLocked(boolean ageLocked) {
        ((Mob) (Object) this).getEntityData().set(tiny_takeover_backport$DATA_AGE_LOCKED, ageLocked);
    }

    @Override
    public int tiny_takeover_backport$getAgeLockParticleTimer() {
        return this.tiny_takeover_backport$ageLockParticleTimer;
    }

    @Override
    public void tiny_takeover_backport$setAgeLockParticleTimer(int timer) {
        this.tiny_takeover_backport$ageLockParticleTimer = timer;
    }

    @Override
    public int tiny_takeover_backport$getCustomAge() {
        return this.tiny_takeover_backport$age;
    }

    @Override
    public void tiny_takeover_backport$setCustomAge(int age) {
        this.tiny_takeover_backport$age = age;
    }

    @Override
    public String tiny_takeover_backport$getSoundVariant() {
        return this.tiny_takeover_backport$soundVariant;
    }

    @Override
    public void tiny_takeover_backport$setSoundVariant(String variant) {
        this.tiny_takeover_backport$soundVariant = variant;
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
            //? if >=1.21 {
    private void tiny_takeover_backport$defineBabyData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        //?} else {
    /*private void tiny_takeover_backport$defineBabyData(CallbackInfo ci) {
        SynchedEntityData builder = ((Mob) (Object) this).getEntityData();
    *///?}
        builder.define(tiny_takeover_backport$DATA_AGE_LOCKED, false);
        if ((Object) this instanceof Squid) {
            builder.define(ModEntityData.SQUID_BABY_ID, false);
        } else if ((Object) this instanceof Dolphin) {
            builder.define(ModEntityData.DOLPHIN_BABY_ID, false);
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void writeAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        tag.putBoolean("AgeLocked", this.tiny_takeover_backport$isAgeLocked());
        tag.putInt("Age", this.tiny_takeover_backport$age);
        if (this.tiny_takeover_backport$soundVariant != null) {
            tag.putString("sound_variant", this.tiny_takeover_backport$soundVariant);
        }
        if ((Object) this instanceof Squid squid) {
            tag.putBoolean("IsBaby", squid.isBaby());
        }
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void readAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        if ((Object) this instanceof Squid) {
            ((ModifiableBaby) this).tiny_takeover_backport$setBaby(tag.getBoolean("IsBaby"));
        }
        this.tiny_takeover_backport$setAgeLocked(tag.getBoolean("AgeLocked"));
        if (tag.contains("Age")) {
            this.tiny_takeover_backport$age = tag.getInt("Age");
        }
        if (tag.contains("sound_variant")) {
            this.tiny_takeover_backport$soundVariant = tag.getString("sound_variant");
        }
    }

    @Inject(method = "aiStep", at = @At("HEAD"))
    private void onAiStep(CallbackInfo ci) {
        Mob mob = (Mob) (Object) this;
        if (this.tiny_takeover_backport$ageLockParticleTimer > 0) {
            if (mob.level().isClientSide() && this.tiny_takeover_backport$ageLockParticleTimer % 2 == 0) {
                boolean locked = this.tiny_takeover_backport$isAgeLocked();
                float yOffset = locked ? 0.2F : 0.0F;
                double x = mob.getRandomX(1.0);
                double y = mob.getY((2.0 * mob.getRandom().nextDouble() - 1.0) * 0.2) + mob.getBbHeight() + yOffset;
                double z = mob.getRandomZ(1.0);
                mob.level().addParticle(
                        locked ? ModRegistry.PAUSE_MOB_GROWTH : ModRegistry.RESET_MOB_GROWTH,
                        x, y, z,
                        0.0, 0.0, 0.0
                );
            }
            this.tiny_takeover_backport$ageLockParticleTimer--;
        }

        if (!mob.level().isClientSide() && mob.isBaby() && (mob instanceof Dolphin || mob instanceof Squid)) {
            if (!this.tiny_takeover_backport$isAgeLocked()) {
                this.tiny_takeover_backport$age++;
                if (this.tiny_takeover_backport$age >= 0) {
                    ((ModifiableBaby) mob).tiny_takeover_backport$setBaby(false);
                }
            }
        }
    }

    @Inject(method = "interact", at = @At("HEAD"), cancellable = true)
    private void tiny_takeover_backport$handleInteractions(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        Mob mob = (Mob) (Object) this;
        ItemStack itemStack = player.getItemInHand(hand);

        if ((mob instanceof Squid && ModConfig.get().spawnBabySquid) || (mob instanceof Dolphin && ModConfig.get().spawnBabyDolphin)) {
            //? if >=1.21 {
            boolean spawnsSelf = itemStack.getItem() instanceof SpawnEggItem egg && egg.spawnsEntity(itemStack, mob.getType());
            //?} else
            //boolean spawnsSelf = itemStack.getItem() instanceof SpawnEggItem egg && egg.spawnsEntity(itemStack.getTag(), mob.getType());
            if (spawnsSelf) {
                if (!mob.level().isClientSide()) {
                    Mob baby = (Mob) mob.getType().create(mob.level());
                    if (baby != null) {
                        ((ModifiableBaby) baby).tiny_takeover_backport$setBaby(true);
                        baby.moveTo(mob.getX(), mob.getY(), mob.getZ(), 0.0F, 0.0F);
                        mob.level().addFreshEntity(baby);
                        if (!player.getAbilities().instabuild) {
                            itemStack.shrink(1);
                        }
                    }
                }
                cir.setReturnValue(InteractionResult.SUCCESS);
            }
        }
    }

    @WrapOperation(method = "interact", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Mob;mobInteract(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;"))
    private InteractionResult tiny_takeover_backport$useGoldenDandelion(Mob mob, Player player, InteractionHand hand, Operation<InteractionResult> original) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (!this.tiny_takeover_backport$canUseGoldenDandelion(mob, itemStack)) {
            return original.call(mob, player, hand);
        }

        boolean locked = !this.tiny_takeover_backport$isAgeLocked();
        this.tiny_takeover_backport$setAgeLocked(locked);
        if (mob instanceof Tadpole) {
            ((TadpoleAccessor) mob).tiny_takeover_backport$setAge(0);
        } else if (mob instanceof ModifiableBaby baby) {
            baby.tiny_takeover_backport$setBaby(true);
        } else {
            mob.setBaby(true);
        }
        this.tiny_takeover_backport$ageLockParticleTimer = 40;

        //? if >=1.21 {
        itemStack.consume(1, player);
        //?} else {
        /*if (!player.getAbilities().instabuild) {
            itemStack.shrink(1);
        }
        *///?}
        if (locked) {
            mob.setPersistenceRequired();
        }

        mob.level().playSound(
                null,
                mob.blockPosition(),
                locked ? ModRegistry.GOLDEN_DANDELION_USE : ModRegistry.GOLDEN_DANDELION_UNUSE,
                SoundSource.PLAYERS,
                1.0F,
                1.0F
        );

        return InteractionResult.sidedSuccess(mob.level().isClientSide());
    }

    @Unique
    private boolean tiny_takeover_backport$canUseGoldenDandelion(Mob mob, ItemStack itemStack) {
        if (!itemStack.is(ModRegistry.GOLDEN_DANDELION_ITEM) || this.tiny_takeover_backport$ageLockParticleTimer != 0) return false;
        if (mob.getType().is(ModTags.CANNOT_BE_AGE_LOCKED)) return false;
        if (mob instanceof Tadpole) return true;
        if (mob instanceof Panda panda && (panda.isScared() || panda.isOnBack())) return false;
        return mob.isBaby() && (mob instanceof AgeableMob || mob instanceof Dolphin || mob instanceof Squid);
    }

    @Inject(method = "finalizeSpawn", at = @At("RETURN"))
    private void tiny_takeover_backport$onFinalizeSpawn(CallbackInfoReturnable<?> cir) {
        Mob mob = (Mob) (Object) this;
        String soundVariant = AnimalSoundVariants.pickRandom(mob.getType(), mob.getRandom());
        if (soundVariant != null) {
            this.tiny_takeover_backport$soundVariant = soundVariant;
        }

        if (mob instanceof Dolphin) {
            if (ModConfig.get().spawnBabyDolphin && mob.getRandom().nextFloat() < 0.10F) {
                ((ModifiableBaby) mob).tiny_takeover_backport$setBaby(true);
            }
        } else if (mob instanceof Squid) {
            if (ModConfig.get().spawnBabySquid && mob.getRandom().nextFloat() < 0.05F) {
                ((ModifiableBaby) mob).tiny_takeover_backport$setBaby(true);
            }
        }
    }
}