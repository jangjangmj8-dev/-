package com.example.myjaddon.common.attack.wou;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.entity.wou.WonderOfUAirplaneDoorEntity;
import com.example.myjaddon.common.entity.wou.WonderOfURainCloudEntity;
import com.example.myjaddon.common.register.SoundRegistry;
import com.example.myjaddon.common.stand.wou.WonderOfUBalance;
import com.example.myjaddon.common.stand.wou.WonderOfUCalamity;
import com.example.myjaddon.common.stand.wou.WonderOfUDoom;
import com.example.myjaddon.common.stand.wou.WonderOfUEntity;
import com.example.myjaddon.common.stand.wou.WonderOfUMoves;
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.NonNull;
import net.arna.jcraft.JCraft;
import net.arna.jcraft.api.attack.MoveType;
import net.arna.jcraft.api.attack.moves.AbstractCounterAttack;
import net.arna.jcraft.common.entity.damage.JDamageSources;
import net.arna.jcraft.common.util.JUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.vehicle.Minecart;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import static net.arna.jcraft.api.Attacks.trueDamage;

/**
 * Ultimate calamity counter. Level 10 targets receive the execution sequence.
 */
public class WonderOfUUltimateCounter extends AbstractCounterAttack<WonderOfUUltimateCounter, WonderOfUEntity> {
    /**
     * Builds the ultimate counter window.
     */
    public WonderOfUUltimateCounter(int cooldown, int windup, int duration, float moveDistance) {
        super(cooldown, windup, duration, moveDistance);
    }

    @Override
    public @NonNull MoveType<WonderOfUUltimateCounter> getMoveType() {
        return Type.INSTANCE;
    }

    @Override
    public void whiff(@NonNull WonderOfUEntity attacker, @NonNull LivingEntity user) {
        attacker.setMove(WonderOfUMoves.COUNTER_MISS, WonderOfUEntity.State.COUNTER_MISS);
        JCraft.stun(user, WonderOfUBalance.COUNTER_MISS_STUN, 0);
    }

    @Override
    public void counter(@NonNull WonderOfUEntity attacker, Entity countered, DamageSource counteredDamageSource) {
        super.counter(attacker, countered, counteredDamageSource);
        if (!(countered instanceof LivingEntity living) || !(attacker.level() instanceof ServerLevel level)) {
            return;
        }
        int calamity = WonderOfUCalamity.level(living);
        attacker.setState(WonderOfUEntity.State.ULTIMATE_HIT);
        if (calamity >= WonderOfUBalance.ULTIMATE_EXECUTE_LEVEL) {
            runExecution(attacker, living, level);
        } else {
            runStandard(attacker, living, level);
        }
    }

    private void runStandard(WonderOfUEntity attacker, LivingEntity living, ServerLevel level) {
        living.setDeltaMovement(living.getDeltaMovement().x, 1.1, living.getDeltaMovement().z);
        living.hurtMarked = true;
        trueDamage(WonderOfUBalance.ULTIMATE_DAMAGE, JDamageSources.stand(attacker), living);
        WonderOfURainCloudEntity.spawnAbove(level, living, WonderOfUBalance.RAIN_DURATION, 4);
        LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
        if (bolt != null) {
            bolt.moveTo(living.getX(), living.getY(), living.getZ());
            bolt.setVisualOnly(true);
            level.addFreshEntity(bolt);
        }
        ExampleAddon.LOGGER.info("Wonder of U ultimate hit {} for {}", living.getName().getString(),
                WonderOfUBalance.ULTIMATE_DAMAGE);
    }

    private void runExecution(WonderOfUEntity attacker, LivingEntity living, ServerLevel level) {
        WonderOfUDoom.begin(living);
        attacker.playSound(SoundRegistry.WONDER_OF_U_CALAMITY.get(), 1.0f, 1.0f);
        Vec3 pos = living.position();
        spawnDebris(level, pos.add(-4, 2, 0), Blocks.REINFORCED_DEEPSLATE.defaultBlockState(), new Vec3(0.9, 0.1, 0));
        spawnDebris(level, pos.add(4, 4, 0), Blocks.ANVIL.defaultBlockState(), new Vec3(-0.7, -0.2, 0));
        Minecart cart = EntityType.MINECART.create(level);
        if (cart != null) {
            cart.moveTo(pos.x - 5, pos.y + 1, pos.z, 0, 0);
            cart.setDeltaMovement(1.2, 0.05, 0);
            level.addFreshEntity(cart);
        }
        WonderOfURainCloudEntity.spawnAbove(level, living,
                WonderOfUBalance.EXECUTE_RAIN_DURATION, WonderOfUBalance.EXECUTE_RAIN_DPS);
        WonderOfUAirplaneDoorEntity.spawnAt(level, living, attacker);
        JUtils.cancelMoves(living);
        ExampleAddon.LOGGER.info("Wonder of U execution started on {}", living.getName().getString());
    }

    private void spawnDebris(ServerLevel level, Vec3 at, net.minecraft.world.level.block.state.BlockState state, Vec3 velocity) {
        FallingBlockEntity falling = FallingBlockEntity.fall(level, BlockPos.containing(at), state);
        falling.setDeltaMovement(velocity);
        falling.hurtMarked = true;
        falling.dropItem = false;
        level.addFreshEntity(falling);
    }

    @Override
    protected @NonNull WonderOfUUltimateCounter getThis() {
        return this;
    }

    @Override
    public @NonNull WonderOfUUltimateCounter copy() {
        return copyExtras(new WonderOfUUltimateCounter(getCooldown(), getWindup(), getDuration(), getMoveDistance()));
    }

    /**
     * Codec type for {@link WonderOfUUltimateCounter}.
     */
    public static class Type extends AbstractCounterAttack.Type<WonderOfUUltimateCounter> {
        public static final Type INSTANCE = new Type();

        @Override
        protected @NonNull App<RecordCodecBuilder.Mu<WonderOfUUltimateCounter>, WonderOfUUltimateCounter> buildCodec(
                RecordCodecBuilder.Instance<WonderOfUUltimateCounter> instance) {
            return baseDefault(instance, WonderOfUUltimateCounter::new);
        }
    }
}
