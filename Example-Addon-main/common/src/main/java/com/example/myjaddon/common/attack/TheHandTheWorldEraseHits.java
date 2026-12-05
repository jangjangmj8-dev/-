package com.example.myjaddon.common.attack;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.stand.TheHandTheWorldEntity;
import net.arna.jcraft.JCraft;
import net.arna.jcraft.api.attack.enums.StunType;
import net.arna.jcraft.api.component.living.CommonHitPropertyComponent;
import net.arna.jcraft.api.registry.JStatusRegistry;
import net.arna.jcraft.api.stand.StandEntity;
import net.arna.jcraft.common.entity.damage.JDamageSources;
import net.arna.jcraft.common.util.JUtils;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

import static net.arna.jcraft.api.Attacks.damageLogic;
import static net.arna.jcraft.api.Attacks.trueDamage;

/**
 * Shared erase hit rules copied from JCraft The Hand special 1.
 */
public final class TheHandTheWorldEraseHits {
    private TheHandTheWorldEraseHits() {
    }

    /**
     * Applies unblockable erase stun and true damage to one target.
     *
     * @param attacker     stand that landed the erase
     * @param target       living entity being erased
     * @param kbVec        knockback vector from the attack
     * @param damageSource stand damage source
     * @param stun         stun ticks
     * @param stunType     stun type ordinal source
     * @param lift         whether the hit lifts the target
     * @param blockStun    block-stun ticks
     * @param hitAnimation hit animation, or null
     * @param damage       true-damage amount
     */
    public static void apply(
            TheHandTheWorldEntity attacker,
            LivingEntity target,
            Vec3 kbVec,
            DamageSource damageSource,
            int stun,
            StunType stunType,
            boolean lift,
            int blockStun,
            CommonHitPropertyComponent.HitAnimation hitAnimation,
            float damage) {
        damageLogic(attacker.getEntityWorld(), target, kbVec, stun, stunType.ordinal(), true,
                0, lift, blockStun, damageSource, attacker.getUserOrThrow(), hitAnimation, true, true);

        target.removeEffect(JStatusRegistry.DAZED.get());
        StandEntity<?, ?> stand = JUtils.getStand(target);
        if (stand != null) {
            stand.blocking = false;
        }
        JCraft.stun(target, stun, 0, attacker);
        trueDamage(damage, JDamageSources.stand(attacker), target);
        ExampleAddon.LOGGER.info(
                "The Hand: The World erase hit dealt {} true damage to {}",
                damage,
                target.getName().getString());
    }
}
