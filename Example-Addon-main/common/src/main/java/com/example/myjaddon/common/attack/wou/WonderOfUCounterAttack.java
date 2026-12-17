package com.example.myjaddon.common.attack.wou;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.stand.wou.WonderOfUBalance;
import com.example.myjaddon.common.stand.wou.WonderOfUCalamity;
import com.example.myjaddon.common.stand.wou.WonderOfUEntity;
import com.example.myjaddon.common.stand.wou.WonderOfUMoves;
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.NonNull;
import net.arna.jcraft.JCraft;
import net.arna.jcraft.api.attack.MoveType;
import net.arna.jcraft.api.attack.moves.AbstractCounterAttack;
import net.arna.jcraft.common.util.JUtils;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/**
 * Utility counter: +3 calamity and a look-direction throw, or a miss stun.
 */
public class WonderOfUCounterAttack extends AbstractCounterAttack<WonderOfUCounterAttack, WonderOfUEntity> {
    /**
     * @param cooldown     counter cooldown
     * @param windup       unused for counters that start immediately
     * @param duration     active counter window
     * @param moveDistance reach used by the counter framework
     */
    public WonderOfUCounterAttack(int cooldown, int windup, int duration, float moveDistance) {
        super(cooldown, windup, duration, moveDistance);
    }

    @Override
    public @NonNull MoveType<WonderOfUCounterAttack> getMoveType() {
        return Type.INSTANCE;
    }

    @Override
    public void onInitiate(WonderOfUEntity attacker) {
        if (attacker.isRemote()) {
            attacker.cancelMove();
            return;
        }
        super.onInitiate(attacker);
    }

    @Override
    public void whiff(@NonNull WonderOfUEntity attacker, @NonNull LivingEntity user) {
        attacker.setMove(WonderOfUMoves.COUNTER_MISS, WonderOfUEntity.State.COUNTER_MISS);
        JCraft.stun(user, WonderOfUBalance.COUNTER_MISS_STUN, 0);
        ExampleAddon.LOGGER.info("Wonder of U counter missed");
    }

    @Override
    public void counter(@NonNull WonderOfUEntity attacker, Entity countered, DamageSource counteredDamageSource) {
        super.counter(attacker, countered, counteredDamageSource);
        if (!(countered instanceof LivingEntity living) || !attacker.hasUser()) {
            return;
        }
        WonderOfUCalamity.add(living, WonderOfUBalance.COUNTER_CALAMITY);
        LivingEntity user = attacker.getUserOrThrow();
        Vec3 throwDir = user.getLookAngle().normalize().scale(WonderOfUBalance.COUNTER_THROW_BLOCKS);
        living.setDeltaMovement(throwDir.x, 0.45, throwDir.z);
        living.hurtMarked = true;
        JCraft.stun(living, 20, 2);
        JUtils.cancelMoves(living);
        attacker.setState(WonderOfUEntity.State.COUNTER_HIT);
        ExampleAddon.LOGGER.info("Wonder of U counter landed on {}", living.getName().getString());
    }

    @Override
    protected @NonNull WonderOfUCounterAttack getThis() {
        return this;
    }

    @Override
    public @NonNull WonderOfUCounterAttack copy() {
        return copyExtras(new WonderOfUCounterAttack(getCooldown(), getWindup(), getDuration(), getMoveDistance()));
    }

    /**
     * Codec type for {@link WonderOfUCounterAttack}.
     */
    public static class Type extends AbstractCounterAttack.Type<WonderOfUCounterAttack> {
        public static final Type INSTANCE = new Type();

        @Override
        protected @NonNull App<RecordCodecBuilder.Mu<WonderOfUCounterAttack>, WonderOfUCounterAttack> buildCodec(
                RecordCodecBuilder.Instance<WonderOfUCounterAttack> instance) {
            return baseDefault(instance, WonderOfUCounterAttack::new);
        }
    }
}
