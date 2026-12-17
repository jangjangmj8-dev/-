package com.example.myjaddon.common.entity.wou;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.stand.wou.WonderOfUCalamity;
import com.example.myjaddon.common.stand.wou.WonderOfUDoom;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import java.util.UUID;

/**
 * Airplane door that homes on a doomed target, breaking blocks, and kills on contact.
 */
public class WonderOfUAirplaneDoorEntity extends Entity {
    private UUID targetId;
    private UUID ownerId;

    /**
     * @param type  entity type
     * @param level world
     */
    public WonderOfUAirplaneDoorEntity(EntityType<? extends WonderOfUAirplaneDoorEntity> type, Level level) {
        super(type, level);
        noPhysics = true;
    }

    /**
     * Spawns the door high above the target.
     *
     * @param level   server world
     * @param target  doomed victim
     * @param attacker stand that started the execution
     */
    public static void spawnAt(ServerLevel level, LivingEntity target, LivingEntity attacker) {
        WonderOfUAirplaneDoorEntity door =
                com.example.myjaddon.common.register.EntityTypeRegistry.AIRPLANE_DOOR.get().create(level);
        if (door == null) {
            return;
        }
        door.targetId = target.getUUID();
        door.ownerId = attacker.getUUID();
        door.moveTo(target.getX(), target.getY() + 25, target.getZ());
        level.addFreshEntity(door);
        ExampleAddon.LOGGER.info("Airplane door spawned for {}", target.getName().getString());
    }

    @Override
    protected void defineSynchedData() {
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        if (tag.hasUUID("Target")) {
            targetId = tag.getUUID("Target");
        }
        if (tag.hasUUID("Owner")) {
            ownerId = tag.getUUID("Owner");
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        if (targetId != null) {
            tag.putUUID("Target", targetId);
        }
        if (ownerId != null) {
            tag.putUUID("Owner", ownerId);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide() || targetId == null) {
            return;
        }
        Entity target = ((ServerLevel) level()).getEntity(targetId);
        if (!(target instanceof LivingEntity living) || !living.isAlive()) {
            discard();
            return;
        }
        Vec3 to = living.position().add(0, living.getBbHeight() * 0.5, 0).subtract(position());
        Vec3 step = to.normalize().scale(0.85);
        setPos(getX() + step.x, getY() + step.y, getZ() + step.z);
        breakAround();
        if (distanceToSqr(living) < 2.25) {
            WonderOfUDoom.end(living);
            living.removeTag(WonderOfUCalamity.DOOM_TAG);
            living.kill();
            ExampleAddon.LOGGER.info("Airplane door executed {}", living.getName().getString());
            discard();
        }
        if (tickCount > 20 * 20) {
            discard();
        }
    }

    private void breakAround() {
        BlockPos center = blockPosition();
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-1, -1, -1), center.offset(1, 1, 1))) {
            if (level().getBlockState(pos).is(Blocks.BEDROCK) || level().getBlockState(pos).isAir()) {
                continue;
            }
            level().destroyBlock(pos, false, this);
        }
    }
}
