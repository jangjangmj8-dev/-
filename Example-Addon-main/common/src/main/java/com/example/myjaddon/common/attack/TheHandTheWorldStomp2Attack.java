package com.example.myjaddon.common.attack;

import com.example.myjaddon.common.stand.TheHandTheWorldEntity;
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.NonNull;
import net.arna.jcraft.api.attack.MoveType;
import net.arna.jcraft.api.attack.moves.AbstractUppercutAttack;
import net.arna.jcraft.api.registry.JStatusRegistry;
import net.arna.jcraft.common.gravity.api.GravityChangerAPI;
import net.arna.jcraft.platform.JComponentPlatformUtils;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

import java.util.Set;

/**
 * The Hand crouching-light follow-up, ported for The Hand: The World.
 */
public class TheHandTheWorldStomp2Attack
        extends AbstractUppercutAttack<TheHandTheWorldStomp2Attack, TheHandTheWorldEntity> {
    /**
     * Builds the second stomp hit with shockwave and knockdown clear.
     *
     * @param cooldown     move cooldown in ticks
     * @param windup       ticks before the hit
     * @param duration     total move length in ticks
     * @param moveDistance forward reach
     * @param damage       damage amount
     * @param stun         stun length in ticks
     * @param hitboxSize   hitbox size
     * @param knockback    knockback strength
     * @param offset       vertical hitbox offset
     * @param strength     uppercut strength
     */
    public TheHandTheWorldStomp2Attack(int cooldown, int windup, int duration, float moveDistance, float damage,
                                       int stun, float hitboxSize, float knockback, float offset, float strength) {
        super(cooldown, windup, duration, moveDistance, damage, stun, hitboxSize, knockback, offset, strength);
    }

    @Override
    public @NonNull MoveType<TheHandTheWorldStomp2Attack> getMoveType() {
        return Type.INSTANCE;
    }

    @Override
    public @NonNull Set<LivingEntity> perform(TheHandTheWorldEntity attacker, LivingEntity user) {
        Set<LivingEntity> targets = super.perform(attacker, user);
        JComponentPlatformUtils.getShockwaveHandler(attacker.level())
                .addShockwave(
                        attacker.position().add(user.getLookAngle()),
                        new Vec3(GravityChangerAPI.getGravityDirection(attacker).step()),
                        2.5f);
        targets.forEach(livingEntity -> livingEntity.removeEffect(JStatusRegistry.KNOCKDOWN.get()));
        return targets;
    }

    @Override
    protected @NonNull TheHandTheWorldStomp2Attack getThis() {
        return this;
    }

    @Override
    public @NonNull TheHandTheWorldStomp2Attack copy() {
        return copyExtras(new TheHandTheWorldStomp2Attack(
                getCooldown(), getWindup(), getDuration(), getMoveDistance(), getDamage(),
                getStun(), getHitboxSize(), getKnockback(), getOffset(), getStrength()));
    }

    /**
     * Codec / registry type for {@link TheHandTheWorldStomp2Attack}.
     */
    public static class Type extends AbstractUppercutAttack.Type<TheHandTheWorldStomp2Attack> {
        public static final Type INSTANCE = new Type();

        @Override
        protected @NonNull App<RecordCodecBuilder.Mu<TheHandTheWorldStomp2Attack>, TheHandTheWorldStomp2Attack>
        buildCodec(RecordCodecBuilder.Instance<TheHandTheWorldStomp2Attack> instance) {
            return uppercutDefault(instance, TheHandTheWorldStomp2Attack::new);
        }
    }
}
