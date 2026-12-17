package com.example.myjaddon.common.entity.wou;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.stand.wou.WonderOfUBalance;
import com.example.myjaddon.common.stand.wou.WonderOfUCalamity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

/**
 * Obladi Oblada rock. Sticks to living targets and scales with stacks; vanishes on floor.
 */
public class WonderOfUObladiProjectile extends ThrowableItemProjectile {
    /**
     * @param type  entity type
     * @param level world
     */
    public WonderOfUObladiProjectile(EntityType<? extends WonderOfUObladiProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.COBBLESTONE;
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (level().isClientSide() || !(result.getEntity() instanceof LivingEntity living)) {
            return;
        }
        if (living == getOwner()) {
            return;
        }
        int stacks = WonderOfUCalamity.obladiStacks(living);
        float damage = WonderOfUBalance.obladiDamage(stacks);
        living.hurt(damageSources().thrown(this, getOwner()), damage);
        WonderOfUCalamity.addObladi(living);
        ExampleAddon.LOGGER.info("Obladi stuck to {} for {} damage (stacks {})",
                living.getName().getString(), damage, stacks + 1);
        // Remain attached visually by riding the target briefly as a marker.
        startRiding(living, true);
        setDeltaMovement(0, 0, 0);
        setNoGravity(true);
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        if (!level().isClientSide()) {
            discard();
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide() && tickCount > 20 * 60) {
            discard();
        }
    }
}
