package com.example.myjaddon.common.entity.wou;

import com.example.myjaddon.ExampleAddon;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.UUID;

/**
 * Follows a target and deals rain damage each second.
 */
public class WonderOfURainCloudEntity extends Entity {
    private static final EntityDataAccessor<Integer> DPS =
            SynchedEntityData.defineId(WonderOfURainCloudEntity.class, EntityDataSerializers.INT);
    private UUID targetId;
    private int life;
    private int tickCounter;

    /**
     * @param type  entity type
     * @param level world
     */
    public WonderOfURainCloudEntity(EntityType<? extends WonderOfURainCloudEntity> type, Level level) {
        super(type, level);
        noPhysics = true;
        setNoGravity(true);
    }

    /**
     * Spawns a rain cloud above a living target.
     *
     * @param level    server world
     * @param target   victim under the cloud
     * @param duration ticks the cloud lasts
     * @param dps      damage applied each second
     */
    public static void spawnAbove(ServerLevel level, LivingEntity target, int duration, int dps) {
        WonderOfURainCloudEntity cloud =
                com.example.myjaddon.common.register.EntityTypeRegistry.RAIN_CLOUD.get().create(level);
        if (cloud == null) {
            return;
        }
        cloud.targetId = target.getUUID();
        cloud.life = duration;
        cloud.setDps(dps);
        Vec3 at = target.position().add(0, target.getBbHeight() + 1.5, 0);
        cloud.moveTo(at.x, at.y, at.z);
        level.addFreshEntity(cloud);
        ExampleAddon.LOGGER.info("Spawned calamity rain over {}", target.getName().getString());
    }

    /**
     * @param dps damage per second
     */
    public void setDps(int dps) {
        entityData.set(DPS, dps);
    }

    /**
     * @return damage per second
     */
    public int getDps() {
        return entityData.get(DPS);
    }

    @Override
    protected void defineSynchedData() {
        entityData.define(DPS, 4);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        life = tag.getInt("Life");
        setDps(tag.getInt("Dps"));
        if (tag.hasUUID("Target")) {
            targetId = tag.getUUID("Target");
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("Life", life);
        tag.putInt("Dps", getDps());
        if (targetId != null) {
            tag.putUUID("Target", targetId);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide()) {
            return;
        }
        life--;
        if (life <= 0 || targetId == null) {
            discard();
            return;
        }
        Entity target = ((ServerLevel) level()).getEntity(targetId);
        if (!(target instanceof LivingEntity living) || !living.isAlive()) {
            discard();
            return;
        }
        setPos(living.getX(), living.getY() + living.getBbHeight() + 1.5, living.getZ());
        tickCounter++;
        if (tickCounter % 20 == 0) {
            living.hurt(damageSources().magic(), getDps());
        }
    }
}
