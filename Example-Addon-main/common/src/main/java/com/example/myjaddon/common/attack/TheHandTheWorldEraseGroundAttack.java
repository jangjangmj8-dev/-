package com.example.myjaddon.common.attack;

import com.example.myjaddon.common.stand.TheHandTheWorldEntity;
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.NonNull;
import net.arna.jcraft.api.attack.MoveType;
import net.arna.jcraft.api.attack.enums.BlockableType;
import net.arna.jcraft.api.attack.moves.AbstractMove;
import net.arna.jcraft.api.attack.moves.AbstractSimpleAttack;
import net.arna.jcraft.common.gravity.api.GravityChangerAPI;
import net.arna.jcraft.common.util.JParticleType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import java.util.Set;

/**
 * Crouching erase that removes the same ground pattern as The Hand special 1.
 */
public class TheHandTheWorldEraseGroundAttack
        extends AbstractSimpleAttack<TheHandTheWorldEraseGroundAttack, TheHandTheWorldEntity> {
    /**
     * Builds a ground-erase attack with The Hand's floor deletion pattern.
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
    public TheHandTheWorldEraseGroundAttack(int cooldown, int windup, int duration, float moveDistance, float damage,
                                            int stun, float hitboxSize, float knockback, float offset) {
        super(cooldown, windup, duration, moveDistance, damage, stun, hitboxSize, knockback, offset);
        withBlockableType(BlockableType.NON_BLOCKABLE);
        withHitSpark(JParticleType.INVERTED_HIT_SPARK_3);
    }

    @Override
    public @NonNull MoveType<TheHandTheWorldEraseGroundAttack> getMoveType() {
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
    public @NonNull Set<LivingEntity> perform(TheHandTheWorldEntity attacker, LivingEntity user) {
        Set<LivingEntity> targets = super.perform(attacker, user);

        final Level level = user.level();
        if (!AbstractMove.mayBreak(user, null)) {
            return targets;
        }

        final Vec3 rotVec = attacker.getLookAngle();
        final Vec3i rotVecI = new Vec3i(
                (int) Math.round(rotVec.x),
                (int) Math.round(rotVec.y),
                (int) Math.round(rotVec.z));
        final Vec3i gravityNormal = GravityChangerAPI.getGravityDirection(user).getNormal();

        final BlockPos lowBlock1 = attacker.getOnPos();
        final BlockPos lowBlock2 = lowBlock1.offset(rotVecI);
        final BlockPos block1 = lowBlock1.subtract(gravityNormal);
        final BlockPos block2 = block1.offset(rotVecI);
        final BlockPos block3 = block2.offset(rotVecI);
        eraseBlock(user, level, lowBlock1);
        eraseBlock(user, level, lowBlock2);
        eraseBlock(user, level, block1);
        eraseBlock(user, level, block2);
        eraseBlock(user, level, block3);

        return targets;
    }

    private void eraseBlock(final LivingEntity user, final Level level, final BlockPos lookedBlock) {
        if (!AbstractMove.mayBreak(user, lookedBlock)) {
            return;
        }
        level.setBlock(lookedBlock, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
    }

    @Override
    protected @NonNull TheHandTheWorldEraseGroundAttack getThis() {
        return this;
    }

    @Override
    public @NonNull TheHandTheWorldEraseGroundAttack copy() {
        return copyExtras(new TheHandTheWorldEraseGroundAttack(
                getCooldown(), getWindup(), getDuration(), getMoveDistance(),
                getDamage(), getStun(), getHitboxSize(), getKnockback(), getOffset()));
    }

    /**
     * Codec / registry type for {@link TheHandTheWorldEraseGroundAttack}.
     */
    public static class Type extends AbstractSimpleAttack.Type<TheHandTheWorldEraseGroundAttack> {
        public static final Type INSTANCE = new Type();

        @Override
        protected @NonNull App<RecordCodecBuilder.Mu<TheHandTheWorldEraseGroundAttack>, TheHandTheWorldEraseGroundAttack>
        buildCodec(RecordCodecBuilder.Instance<TheHandTheWorldEraseGroundAttack> instance) {
            return attackDefault(instance, TheHandTheWorldEraseGroundAttack::new);
        }
    }
}
