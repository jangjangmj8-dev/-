package com.example.myjaddon.common.attack.wou;

import com.example.myjaddon.common.stand.wou.WonderOfUEntity;
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.IntCollection;
import lombok.NonNull;
import net.arna.jcraft.api.attack.MoveType;
import net.arna.jcraft.api.attack.moves.AbstractMultiHitAttack;

/**
 * Cream-style three-beat cane barrage. The finisher supplies the fist and calamity.
 */
public class WonderOfUBarrageAttack extends AbstractMultiHitAttack<WonderOfUBarrageAttack, WonderOfUEntity> {
    /**
     * @param hitMoments tick indices of the cane hits
     */
    public WonderOfUBarrageAttack(int cooldown, int duration, float moveDistance, float damage, int stun,
                                  float hitboxSize, float knockback, float offset, @NonNull IntCollection hitMoments) {
        super(cooldown, duration, moveDistance, damage, stun, hitboxSize, knockback, offset, hitMoments);
    }

    @Override
    public @NonNull MoveType<WonderOfUBarrageAttack> getMoveType() {
        return Type.INSTANCE;
    }

    @Override
    protected @NonNull WonderOfUBarrageAttack getThis() {
        return this;
    }

    @Override
    public @NonNull WonderOfUBarrageAttack copy() {
        return copyExtras(new WonderOfUBarrageAttack(
                getCooldown(), getDuration(), getMoveDistance(), getDamage(), getStun(),
                getHitboxSize(), getKnockback(), getOffset(), getHitMoments()));
    }

    /**
     * Codec type for {@link WonderOfUBarrageAttack}.
     */
    public static class Type extends AbstractMultiHitAttack.Type<WonderOfUBarrageAttack> {
        public static final Type INSTANCE = new Type();

        @Override
        protected @NonNull App<RecordCodecBuilder.Mu<WonderOfUBarrageAttack>, WonderOfUBarrageAttack> buildCodec(
                RecordCodecBuilder.Instance<WonderOfUBarrageAttack> instance) {
            return multiHitDefault(instance, WonderOfUBarrageAttack::new);
        }
    }
}
