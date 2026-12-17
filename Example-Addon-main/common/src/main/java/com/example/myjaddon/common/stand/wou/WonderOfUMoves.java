package com.example.myjaddon.common.stand.wou;

import com.example.myjaddon.common.attack.wou.WonderOfUBarrageAttack;
import com.example.myjaddon.common.attack.wou.WonderOfUCalamitySimpleAttack;
import com.example.myjaddon.common.attack.wou.WonderOfUCounterAttack;
import com.example.myjaddon.common.attack.wou.WonderOfUDodoMove;
import com.example.myjaddon.common.attack.wou.WonderOfUGrabHitAttack;
import com.example.myjaddon.common.attack.wou.WonderOfUObladiMove;
import com.example.myjaddon.common.attack.wou.WonderOfURainMove;
import com.example.myjaddon.common.attack.wou.WonderOfUUltimateCounter;
import com.example.myjaddon.common.register.SoundRegistry;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.arna.jcraft.api.attack.MoveMap;
import net.arna.jcraft.api.attack.StateContainer;
import net.arna.jcraft.api.attack.enums.MoveClass;
import net.arna.jcraft.api.component.living.CommonHitPropertyComponent;
import net.arna.jcraft.api.registry.JSoundRegistry;
import net.arna.jcraft.common.attack.moves.shared.CounterMissMove;
import net.arna.jcraft.common.attack.moves.shared.GrabAttack;
import net.arna.jcraft.common.attack.moves.shared.KnockdownAttack;
import net.arna.jcraft.common.attack.moves.shared.PilotModeMove;
import net.arna.jcraft.common.attack.moves.shared.SimpleAttack;
import net.arna.jcraft.common.attack.moves.shared.TossChargeMove;
import net.arna.jcraft.common.attack.moves.shared.TossMove;
import net.arna.jcraft.common.util.JParticleType;
import net.minecraft.network.chat.Component;

/**
 * Registers Wonder of U's full move map.
 */
public final class WonderOfUMoves {
    public static final SimpleAttack<WonderOfUEntity> LIGHT_FOLLOWUP = new SimpleAttack<WonderOfUEntity>(
            0, 6, 10, 0.75f, WonderOfUBalance.LIGHT_DAMAGE, 10, 1.5f, 0.2f, -0.1f)
            .withAnim(WonderOfUEntity.State.LIGHT_FOLLOWUP)
            .withImpactSound(JSoundRegistry.IMPACT_1)
            .withInfo(Component.literal("Cane (2)"), Component.literal("Second cane strike."));

    public static final KnockdownAttack<WonderOfUEntity> SWEEP = new KnockdownAttack<WonderOfUEntity>(
            WonderOfUBalance.SWEEP_COOLDOWN, 8, 14, 0.75f, WonderOfUBalance.SWEEP_DAMAGE,
            12, 1.5f, 0.25f, 0.2f, 25)
            .withAnim(WonderOfUEntity.State.SWEEP)
            .withImpactSound(JSoundRegistry.IMPACT_1)
            .withHitAnimation(CommonHitPropertyComponent.HitAnimation.LOW)
            .withInfo(Component.literal("Trip"), Component.literal("Knocks the target down. Blockable."));

    public static final SimpleAttack<WonderOfUEntity> LIGHT = new SimpleAttack<WonderOfUEntity>(
            WonderOfUBalance.LIGHT_COOLDOWN, 5, 10, 0.75f, WonderOfUBalance.LIGHT_DAMAGE, 10, 1.5f, 0.2f, -0.1f)
            .withFollowup(LIGHT_FOLLOWUP)
            .withCrouchingVariant(SWEEP)
            .withImpactSound(JSoundRegistry.IMPACT_1)
            .withInfo(Component.literal("Cane"), Component.literal("Two cane hits. Blockable. 0.4s cooldown."));

    public static final WonderOfUCalamitySimpleAttack HEAVY = new WonderOfUCalamitySimpleAttack(
            WonderOfUBalance.HEAVY_COOLDOWN, 12, 22, 0.85f, WonderOfUBalance.HEAVY_DAMAGE, 14, 1.75f, 0.35f, 0f, 1)
            .withAnim(WonderOfUEntity.State.HEAVY)
            .withSound(SoundRegistry.WONDER_OF_U_FLOW)
            .withImpactSound(JSoundRegistry.IMPACT_3)
            .withHitSpark(JParticleType.HIT_SPARK_2)
            .withHyperArmor()
            .withInfo(Component.literal("Heavy"),
                    Component.literal("Armored. Applies calamity 1 for 3 minutes."));

    public static final WonderOfUCalamitySimpleAttack BARRAGE_FINISHER = new WonderOfUCalamitySimpleAttack(
            0, 4, 8, 0.75f, WonderOfUBalance.BARRAGE_FINISHER_DAMAGE, 12, 1.6f, 0.3f, 0f, 1)
            .withImpactSound(JSoundRegistry.IMPACT_3)
            .withHitSpark(JParticleType.HIT_SPARK_2)
            .withInfo(Component.literal("Barrage Finisher"), Component.literal("Fist finish. Adds calamity."));

    public static final WonderOfUBarrageAttack BARRAGE = new WonderOfUBarrageAttack(
            WonderOfUBalance.BARRAGE_COOLDOWN, 30, 0.75f, WonderOfUBalance.BARRAGE_HIT_DAMAGE, 10,
            1.5f, 0.2f, 0f, IntSet.of(8, 14))
            .withFinisher(20, BARRAGE_FINISHER)
            .withSound(JSoundRegistry.WS_BARRAGE)
            .withImpactSound(JSoundRegistry.IMPACT_1)
            .withInfo(Component.literal("Barrage"),
                    Component.literal("Cane, cane, fist. Full connect adds calamity."));

    public static final CounterMissMove<WonderOfUEntity> COUNTER_MISS =
            new CounterMissMove<>(WonderOfUBalance.COUNTER_MISS_STUN);

    public static final PilotModeMove<WonderOfUEntity> PILOT = new PilotModeMove<WonderOfUEntity>(
            WonderOfUBalance.PILOT_COOLDOWN)
            .withInfo(Component.literal("Pilot Mode"),
                    Component.literal("Control Wonder of U through walls. Press again to exit."));

    public static final WonderOfUCounterAttack COUNTER = new WonderOfUCounterAttack(
            WonderOfUBalance.COUNTER_COOLDOWN, 0, WonderOfUBalance.COUNTER_DURATION, 1.0f)
            .withCrouchingVariant(PILOT)
            .withSound(SoundRegistry.WONDER_OF_U_COUNTER)
            .withInfo(Component.literal("Counter"),
                    Component.literal("1s counter. Hit: +3 calamity and 7-block throw. Miss: 1s stun. No pilot."));

    public static final WonderOfUDodoMove DODO = new WonderOfUDodoMove(
            WonderOfUBalance.DODO_COOLDOWN, 10, 18, 1.0f)
            .withAnim(WonderOfUEntity.State.DODO)
            .withInfo(Component.literal("Do Do Do De Da Da Da"),
                    Component.literal("Spawns a rock creature that seeks the nearest mob."));

    public static final WonderOfUObladiMove OBLADI = new WonderOfUObladiMove(
            WonderOfUBalance.OBLADI_COOLDOWN, 8, 16, 1.0f)
            .withCrouchingVariant(DODO)
            .withInfo(Component.literal("Obladi Oblada"),
                    Component.literal("Throws a sticking rock. Stacks raise damage forever."));

    public static final WonderOfURainMove RAIN = new WonderOfURainMove(120, 10, 20, 1.0f)
            .withSound(SoundRegistry.WONDER_OF_U_RAIN)
            .withInfo(Component.literal("Rain of Calamity"),
                    Component.literal("Clouds over calamity 3+ foes in 10 blocks. Adds calamity 1."));

    public static final WonderOfUGrabHitAttack GRAB_HIT = new WonderOfUGrabHitAttack(
            0, 12, 18, 0.75f, 8f, 14, 1.5f, 0f, 0f)
            .withImpactSound(JSoundRegistry.IMPACT_3)
            .withInfo(Component.literal("Grab Hit"), Component.literal("Hand into the face. Calamity scales damage."));

    public static final GrabAttack<WonderOfUEntity, WonderOfUEntity.State> GRAB = new GrabAttack<>(
            WonderOfUBalance.GRAB_COOLDOWN, 10, 20, 0.75f, 0f, 14, 1.5f, 0f, 0f,
            GRAB_HIT, StateContainer.of(WonderOfUEntity.State.GRAB_HIT))
            .withInfo(Component.literal("Grab"), Component.literal("Grab then face crush. +2 calamity."));

    public static final WonderOfUUltimateCounter ULTIMATE = new WonderOfUUltimateCounter(
            WonderOfUBalance.ULTIMATE_COOLDOWN, 0, WonderOfUBalance.COUNTER_DURATION, 1.0f)
            .withSound(SoundRegistry.WONDER_OF_U_ULTIMATE)
            .withInfo(Component.literal("Calamity"),
                    Component.literal("Counter. Below 10: uppercut + lightning. At 10: execution."));

    public static final TossMove<WonderOfUEntity> TOSS = new TossMove<WonderOfUEntity>(0, 1, 1, 0.75f, 0.13f)
            .withAnim(WonderOfUEntity.State.ITEM_TOSS);
    public static final TossChargeMove<WonderOfUEntity> TOSS_CHARGE =
            new TossChargeMove<WonderOfUEntity>(70, 21, 40, 1.0f, 10).withFollowup(TOSS);

    private WonderOfUMoves() {
    }

    /**
     * Builds the default Wonder of U move map.
     *
     * @param moves map being filled
     */
    public static void register(MoveMap<WonderOfUEntity, WonderOfUEntity.State> moves) {
        var light = moves.register(MoveClass.LIGHT, LIGHT, WonderOfUEntity.State.LIGHT);
        light.withFollowup(WonderOfUEntity.State.LIGHT_FOLLOWUP);
        light.withCrouchingVariant(WonderOfUEntity.State.SWEEP);

        moves.register(MoveClass.HEAVY, HEAVY, WonderOfUEntity.State.HEAVY);
        moves.register(MoveClass.BARRAGE, BARRAGE, WonderOfUEntity.State.BARRAGE);

        moves.register(MoveClass.SPECIAL1, RAIN, WonderOfUEntity.State.RAIN);
        moves.register(MoveClass.SPECIAL2, OBLADI, WonderOfUEntity.State.OBLADI)
                .withCrouchingVariant(WonderOfUEntity.State.DODO);
        moves.registerImmediate(MoveClass.SPECIAL3, GRAB, WonderOfUEntity.State.GRAB);

        moves.register(MoveClass.UTILITY, COUNTER, WonderOfUEntity.State.COUNTER)
                .withCrouchingVariant(WonderOfUEntity.State.PILOT);

        moves.register(MoveClass.ULTIMATE, ULTIMATE, WonderOfUEntity.State.ULTIMATE);
        moves.register(MoveClass.TOSS, TOSS_CHARGE, WonderOfUEntity.State.ITEM_TOSS_CHARGE)
                .withFollowup(WonderOfUEntity.State.ITEM_TOSS);
    }
}
