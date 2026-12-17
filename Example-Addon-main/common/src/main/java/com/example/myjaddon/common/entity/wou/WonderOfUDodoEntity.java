package com.example.myjaddon.common.entity.wou;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.stand.wou.WonderOfUBalance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/**
 * Do Do Do De Da Da Da — seeks the nearest non-owner mob at fixed Y.
 */
public class WonderOfUDodoEntity extends PathfinderMob {
    private LivingEntity owner;
    private double lockedY;

    /**
     * @param type  entity type
     * @param level world
     */
    public WonderOfUDodoEntity(EntityType<? extends WonderOfUDodoEntity> type, Level level) {
        super(type, level);
        lockedY = getY();
    }

    /**
     * @param owner stand user who summoned this creature
     */
    public void setOwner(LivingEntity owner) {
        this.owner = owner;
    }

    /**
     * @return attributes matching a durable baby-zombie-speed rock creature
     */
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, WonderOfUBalance.DODO_HEALTH)
                .add(Attributes.MOVEMENT_SPEED, WonderOfUBalance.DODO_SPEED)
                .add(Attributes.ATTACK_DAMAGE, WonderOfUBalance.DODO_DAMAGE)
                .add(Attributes.FOLLOW_RANGE, 40.0);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, true));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Mob.class, 10, true, false,
                living -> living != owner && !(living instanceof WonderOfUDodoEntity)));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false,
                living -> living != owner));
    }

    @Override
    public void tick() {
        super.tick();
        // Keep altitude fixed (user "Z" = height in this kit's terms).
        setPos(getX(), lockedY, getZ());
        setDeltaMovement(getDeltaMovement().x, 0, getDeltaMovement().z);
    }

    @Override
    public boolean doHurtTarget(net.minecraft.world.entity.Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living && !level().isClientSide()) {
            living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, WonderOfUBalance.DODO_EFFECT_TICKS, 1));
            living.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, WonderOfUBalance.DODO_EFFECT_TICKS, 0));
            living.addEffect(new MobEffectInstance(MobEffects.HUNGER, WonderOfUBalance.DODO_EFFECT_TICKS, 1));
            living.hurt(damageSources().mobAttack(this), WonderOfUBalance.DODO_DAMAGE);
            ExampleAddon.LOGGER.info("Do Do Do De Da Da Da hit {}", living.getName().getString());
            discard();
        }
        return hit;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        return super.hurt(source, amount);
    }
}
