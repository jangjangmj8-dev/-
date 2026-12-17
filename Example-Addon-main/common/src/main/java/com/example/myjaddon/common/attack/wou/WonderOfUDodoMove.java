package com.example.myjaddon.common.attack.wou;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.entity.wou.WonderOfUDodoEntity;
import com.example.myjaddon.common.register.EntityTypeRegistry;
import com.example.myjaddon.common.stand.wou.WonderOfUEntity;
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.NonNull;
import net.arna.jcraft.api.attack.MoveType;
import net.arna.jcraft.api.attack.moves.AbstractMove;
import net.minecraft.world.entity.LivingEntity;

import java.util.Set;

/**
 * Crouching special 2 — summons Do Do Do De Da Da Da.
 */
public class WonderOfUDodoMove extends AbstractMove<WonderOfUDodoMove, WonderOfUEntity> {
    /**
     * Builds the Dodo summon.
     */
    public WonderOfUDodoMove(int cooldown, int windup, int duration, float moveDistance) {
        super(cooldown, windup, duration, moveDistance);
    }

    @Override
    public @NonNull MoveType<WonderOfUDodoMove> getMoveType() {
        return Type.INSTANCE;
    }

    @Override
    public @NonNull Set<LivingEntity> perform(WonderOfUEntity attacker, LivingEntity user) {
        WonderOfUDodoEntity dodo = EntityTypeRegistry.DODO.get().create(attacker.level());
        if (dodo == null) {
            return Set.of();
        }
        dodo.setOwner(user);
        dodo.moveTo(attacker.getX(), attacker.getY(), attacker.getZ(), attacker.getYRot(), 0);
        attacker.level().addFreshEntity(dodo);
        ExampleAddon.LOGGER.info("Wonder of U summoned Do Do Do De Da Da Da");
        return Set.of();
    }

    @Override
    protected @NonNull WonderOfUDodoMove getThis() {
        return this;
    }

    @Override
    public @NonNull WonderOfUDodoMove copy() {
        return copyExtras(new WonderOfUDodoMove(getCooldown(), getWindup(), getDuration(), getMoveDistance()));
    }

    /**
     * Codec type for {@link WonderOfUDodoMove}.
     */
    public static class Type extends AbstractMove.Type<WonderOfUDodoMove> {
        public static final Type INSTANCE = new Type();

        @Override
        protected @NonNull App<RecordCodecBuilder.Mu<WonderOfUDodoMove>, WonderOfUDodoMove> buildCodec(
                RecordCodecBuilder.Instance<WonderOfUDodoMove> instance) {
            return baseDefault(instance, WonderOfUDodoMove::new);
        }
    }
}
