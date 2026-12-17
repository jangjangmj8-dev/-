package com.example.myjaddon.common.attack.wou;

import com.example.myjaddon.common.stand.wou.WonderOfUCalamity;
import com.example.myjaddon.common.stand.wou.WonderOfUEntity;
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.NonNull;
import net.arna.jcraft.api.attack.MoveType;
import net.arna.jcraft.api.attack.moves.AbstractSimpleAttack;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/**
 * Simple hit that also raises the target's calamity level.
 */
public class WonderOfUCalamitySimpleAttack
        extends AbstractSimpleAttack<WonderOfUCalamitySimpleAttack, WonderOfUEntity> {
    private final int calamityGain;

    /**
     * @param calamityGain calamity levels added on a successful hit
     */
    public WonderOfUCalamitySimpleAttack(int cooldown, int windup, int duration, float moveDistance, float damage,
                                         int stun, float hitboxSize, float knockback, float offset, int calamityGain) {
        super(cooldown, windup, duration, moveDistance, damage, stun, hitboxSize, knockback, offset);
        this.calamityGain = calamityGain;
    }

    @Override
    public @NonNull MoveType<WonderOfUCalamitySimpleAttack> getMoveType() {
        return Type.INSTANCE;
    }

    @Override
    protected void processTarget(WonderOfUEntity attacker, LivingEntity target, Vec3 kbVec, DamageSource damageSource) {
        super.processTarget(attacker, target, kbVec, damageSource);
        if (calamityGain > 0) {
            WonderOfUCalamity.add(target, calamityGain);
        }
    }

    @Override
    protected @NonNull WonderOfUCalamitySimpleAttack getThis() {
        return this;
    }

    @Override
    public @NonNull WonderOfUCalamitySimpleAttack copy() {
        return copyExtras(new WonderOfUCalamitySimpleAttack(
                getCooldown(), getWindup(), getDuration(), getMoveDistance(), getDamage(), getStun(),
                getHitboxSize(), getKnockback(), getOffset(), calamityGain));
    }

    /**
     * Codec type for {@link WonderOfUCalamitySimpleAttack}.
     */
    public static class Type extends AbstractSimpleAttack.Type<WonderOfUCalamitySimpleAttack> {
        public static final Type INSTANCE = new Type();

        @Override
        protected @NonNull App<RecordCodecBuilder.Mu<WonderOfUCalamitySimpleAttack>, WonderOfUCalamitySimpleAttack>
        buildCodec(RecordCodecBuilder.Instance<WonderOfUCalamitySimpleAttack> instance) {
            return attackDefault(instance, (c, w, d, md, dmg, s, hb, kb, o) ->
                    new WonderOfUCalamitySimpleAttack(c, w, d, md, dmg, s, hb, kb, o, 1));
        }
    }
}
