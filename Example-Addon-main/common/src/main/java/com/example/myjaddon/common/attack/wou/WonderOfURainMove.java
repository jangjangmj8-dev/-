package com.example.myjaddon.common.attack.wou;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.entity.wou.WonderOfURainCloudEntity;
import com.example.myjaddon.common.stand.wou.WonderOfUBalance;
import com.example.myjaddon.common.stand.wou.WonderOfUCalamity;
import com.example.myjaddon.common.stand.wou.WonderOfUEntity;
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.NonNull;
import net.arna.jcraft.api.attack.MoveType;
import net.arna.jcraft.api.attack.moves.AbstractMove;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

import java.util.HashSet;
import java.util.Set;

/**
 * Special 1 — rain clouds over nearby calamity 3+ targets.
 */
public class WonderOfURainMove extends AbstractMove<WonderOfURainMove, WonderOfUEntity> {
    /**
     * Builds the rain of calamity cast.
     */
    public WonderOfURainMove(int cooldown, int windup, int duration, float moveDistance) {
        super(cooldown, windup, duration, moveDistance);
    }

    @Override
    public @NonNull MoveType<WonderOfURainMove> getMoveType() {
        return Type.INSTANCE;
    }

    @Override
    public @NonNull Set<LivingEntity> perform(WonderOfUEntity attacker, LivingEntity user) {
        if (!(attacker.level() instanceof ServerLevel level)) {
            return Set.of();
        }
        AABB box = user.getBoundingBox().inflate(WonderOfUBalance.RAIN_RADIUS);
        Set<LivingEntity> hit = new HashSet<>();
        for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, box)) {
            if (entity == user || entity == attacker) {
                continue;
            }
            if (!(entity instanceof Mob) && !(entity instanceof Player)) {
                continue;
            }
            int levelCalamity = WonderOfUCalamity.level(entity);
            if (levelCalamity < WonderOfUBalance.RAIN_MIN_LEVEL) {
                continue;
            }
            WonderOfUCalamity.add(entity, 1);
            int dps = WonderOfUBalance.rainDamagePerSecond(WonderOfUCalamity.level(entity));
            WonderOfURainCloudEntity.spawnAbove(level, entity, WonderOfUBalance.RAIN_DURATION, dps);
            hit.add(entity);
        }
        if (hit.isEmpty() && user instanceof ServerPlayer player) {
            player.displayClientMessage(
                    Component.translatable("message.thehandtheworld.wonder_of_u.no_target"), true);
            ExampleAddon.LOGGER.info("Wonder of U rain found no valid targets");
        } else {
            ExampleAddon.LOGGER.info("Wonder of U rain hit {} target(s)", hit.size());
        }
        return hit;
    }

    @Override
    protected @NonNull WonderOfURainMove getThis() {
        return this;
    }

    @Override
    public @NonNull WonderOfURainMove copy() {
        return copyExtras(new WonderOfURainMove(getCooldown(), getWindup(), getDuration(), getMoveDistance()));
    }

    /**
     * Codec type for {@link WonderOfURainMove}.
     */
    public static class Type extends AbstractMove.Type<WonderOfURainMove> {
        public static final Type INSTANCE = new Type();

        @Override
        protected @NonNull App<RecordCodecBuilder.Mu<WonderOfURainMove>, WonderOfURainMove> buildCodec(
                RecordCodecBuilder.Instance<WonderOfURainMove> instance) {
            return baseDefault(instance, WonderOfURainMove::new);
        }
    }
}
