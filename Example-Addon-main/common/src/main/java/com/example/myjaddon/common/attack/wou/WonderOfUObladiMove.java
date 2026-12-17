package com.example.myjaddon.common.attack.wou;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.entity.wou.WonderOfUObladiProjectile;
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
 * Special 2 — throws Obladi Oblada, a sticking rock creature projectile.
 */
public class WonderOfUObladiMove extends AbstractMove<WonderOfUObladiMove, WonderOfUEntity> {
    /**
     * Builds the Obladi throw.
     */
    public WonderOfUObladiMove(int cooldown, int windup, int duration, float moveDistance) {
        super(cooldown, windup, duration, moveDistance);
    }

    @Override
    public @NonNull MoveType<WonderOfUObladiMove> getMoveType() {
        return Type.INSTANCE;
    }

    @Override
    public @NonNull Set<LivingEntity> perform(WonderOfUEntity attacker, LivingEntity user) {
        WonderOfUObladiProjectile rock = EntityTypeRegistry.OBLADI_PROJECTILE.get().create(attacker.level());
        if (rock == null) {
            return Set.of();
        }
        rock.setOwner(user);
        rock.setPos(attacker.getEyePosition());
        rock.shootFromRotation(user, user.getXRot(), user.getYRot(), 0f, 1.6f, 0.5f);
        attacker.level().addFreshEntity(rock);
        ExampleAddon.LOGGER.info("Wonder of U threw Obladi Oblada");
        return Set.of();
    }

    @Override
    protected @NonNull WonderOfUObladiMove getThis() {
        return this;
    }

    @Override
    public @NonNull WonderOfUObladiMove copy() {
        return copyExtras(new WonderOfUObladiMove(getCooldown(), getWindup(), getDuration(), getMoveDistance()));
    }

    /**
     * Codec type for {@link WonderOfUObladiMove}.
     */
    public static class Type extends AbstractMove.Type<WonderOfUObladiMove> {
        public static final Type INSTANCE = new Type();

        @Override
        protected @NonNull App<RecordCodecBuilder.Mu<WonderOfUObladiMove>, WonderOfUObladiMove> buildCodec(
                RecordCodecBuilder.Instance<WonderOfUObladiMove> instance) {
            return baseDefault(instance, WonderOfUObladiMove::new);
        }
    }
}
