package com.example.myjaddon.common.attack.wou;

import com.example.myjaddon.common.stand.wou.WonderOfUBalance;
import com.example.myjaddon.common.stand.wou.WonderOfUCalamity;
import com.example.myjaddon.common.stand.wou.WonderOfUEntity;
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.NonNull;
import net.arna.jcraft.api.attack.MoveType;
import net.arna.jcraft.api.attack.moves.AbstractSimpleAttack;
import net.arna.jcraft.common.entity.damage.JDamageSources;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

import static net.arna.jcraft.api.Attacks.trueDamage;

/**
 * Grab confirm that scales with calamity and then adds two more levels.
 */
public class WonderOfUGrabHitAttack extends AbstractSimpleAttack<WonderOfUGrabHitAttack, WonderOfUEntity> {
    /**
     * Builds the face-crush confirm. Base damage is replaced per target.
     */
    public WonderOfUGrabHitAttack(int cooldown, int windup, int duration, float moveDistance, float damage,
                                  int stun, float hitboxSize, float knockback, float offset) {
        super(cooldown, windup, duration, moveDistance, damage, stun, hitboxSize, knockback, offset);
    }

    @Override
    public @NonNull MoveType<WonderOfUGrabHitAttack> getMoveType() {
        return Type.INSTANCE;
    }

    @Override
    protected void processTarget(WonderOfUEntity attacker, LivingEntity target, Vec3 kbVec, DamageSource damageSource) {
        float damage = WonderOfUBalance.grabDamage(WonderOfUCalamity.level(target));
        WonderOfUCalamity.add(target, WonderOfUBalance.GRAB_CALAMITY);
        trueDamage(damage, JDamageSources.stand(attacker), target);
    }

    @Override
    protected @NonNull WonderOfUGrabHitAttack getThis() {
        return this;
    }

    @Override
    public @NonNull WonderOfUGrabHitAttack copy() {
        return copyExtras(new WonderOfUGrabHitAttack(
                getCooldown(), getWindup(), getDuration(), getMoveDistance(), getDamage(), getStun(),
                getHitboxSize(), getKnockback(), getOffset()));
    }

    /**
     * Codec type for {@link WonderOfUGrabHitAttack}.
     */
    public static class Type extends AbstractSimpleAttack.Type<WonderOfUGrabHitAttack> {
        public static final Type INSTANCE = new Type();

        @Override
        protected @NonNull App<RecordCodecBuilder.Mu<WonderOfUGrabHitAttack>, WonderOfUGrabHitAttack> buildCodec(
                RecordCodecBuilder.Instance<WonderOfUGrabHitAttack> instance) {
            return attackDefault(instance, WonderOfUGrabHitAttack::new);
        }
    }
}
