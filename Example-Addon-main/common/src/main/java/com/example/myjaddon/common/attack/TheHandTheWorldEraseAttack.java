package com.example.myjaddon.common.attack;

import com.example.myjaddon.common.stand.TheHandTheWorldEntity;
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.NonNull;
import net.arna.jcraft.api.attack.MoveType;
import net.arna.jcraft.api.attack.enums.BlockableType;
import net.arna.jcraft.api.attack.moves.AbstractSimpleAttack;
import net.arna.jcraft.common.util.JParticleType;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/**
 * The Hand erase hit for The Hand: The World.
 * Copies JCraft special 1: unblockable, inverted spark, true damage.
 */
public class TheHandTheWorldEraseAttack
        extends AbstractSimpleAttack<TheHandTheWorldEraseAttack, TheHandTheWorldEntity> {
    /**
     * Builds an erase-style attack with the same combat rules as The Hand special 1.
     *
     * @param cooldown     move cooldown in ticks
     * @param windup       ticks before the hit
     * @param duration     total move length in ticks
     * @param moveDistance forward reach
     * @param damage       true-damage amount applied on hit
     * @param stun         stun length in ticks
     * @param hitboxSize   hitbox size
     * @param knockback    knockback strength
     * @param offset       vertical hitbox offset
     */
    public TheHandTheWorldEraseAttack(int cooldown, int windup, int duration, float moveDistance, float damage,
                                      int stun, float hitboxSize, float knockback, float offset) {
        super(cooldown, windup, duration, moveDistance, damage, stun, hitboxSize, knockback, offset);
        withBlockableType(BlockableType.NON_BLOCKABLE);
        withHitSpark(JParticleType.INVERTED_HIT_SPARK_3);
    }

    @Override
    public @NonNull MoveType<TheHandTheWorldEraseAttack> getMoveType() {
        return Type.INSTANCE;
    }

    @Override
    protected void processTarget(final TheHandTheWorldEntity attacker, final LivingEntity target,
                                 final Vec3 kbVec, final DamageSource damageSource) {
        TheHandTheWorldEraseHits.apply(
                attacker,
                target,
                kbVec,
                damageSource,
                getStun(),
                getStunType(),
                isLift(),
                getBlockStun(),
                getHitAnimation(),
                getDamage());
    }

    @Override
    protected @NonNull TheHandTheWorldEraseAttack getThis() {
        return this;
    }

    @Override
    public @NonNull TheHandTheWorldEraseAttack copy() {
        return copyExtras(new TheHandTheWorldEraseAttack(
                getCooldown(), getWindup(), getDuration(), getMoveDistance(),
                getDamage(), getStun(), getHitboxSize(), getKnockback(), getOffset()));
    }

    /**
     * Codec / registry type for {@link TheHandTheWorldEraseAttack}.
     */
    public static class Type extends AbstractSimpleAttack.Type<TheHandTheWorldEraseAttack> {
        public static final Type INSTANCE = new Type();

        @Override
        protected @NonNull App<RecordCodecBuilder.Mu<TheHandTheWorldEraseAttack>, TheHandTheWorldEraseAttack> buildCodec(
                RecordCodecBuilder.Instance<TheHandTheWorldEraseAttack> instance) {
            return attackDefault(instance, TheHandTheWorldEraseAttack::new);
        }
    }
}
