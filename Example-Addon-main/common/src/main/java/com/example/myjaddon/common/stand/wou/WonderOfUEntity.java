package com.example.myjaddon.common.stand.wou;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.register.SoundRegistry;
import com.example.myjaddon.common.register.StandTypeRegistry;
import lombok.NonNull;
import mod.azure.azurelib.animation.dispatch.command.AzCommand;
import mod.azure.azurelib.animation.play_behavior.AzPlayBehaviors;
import net.arna.jcraft.JCraft;
import net.arna.jcraft.api.Attacks;
import net.arna.jcraft.api.attack.MoveSet;
import net.arna.jcraft.api.attack.MoveSetManager;
import net.arna.jcraft.api.attack.enums.MoveClass;
import net.arna.jcraft.api.stand.StandData;
import net.arna.jcraft.api.stand.StandEntity;
import net.arna.jcraft.api.stand.StandInfo;
import net.arna.jcraft.api.stand.SummonData;
import net.arna.jcraft.common.util.StandAnimationState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * Wonder of U — calamity-focused stand with counter, pilot, and rock creatures.
 */
public class WonderOfUEntity extends StandEntity<WonderOfUEntity, WonderOfUEntity.State> {
    public static final MoveSet<WonderOfUEntity, State> MOVE_SET = MoveSetManager.create(
            StandTypeRegistry.WONDER_OF_U,
            WonderOfUMoves::register,
            State.class);

    public static final StandData DATA = StandData.builder()
            .info(StandInfo.builder()
                    .name(Component.translatable("entity.thehandtheworld.wonder_of_u"))
                    .proCount(4)
                    .conCount(2)
                    .freeSpace(Component.translatable("entity.thehandtheworld.wonder_of_u.desc"))
                    .skinName(Component.literal("Pursuit"))
                    .skinName(Component.literal("Flow"))
                    .skinName(Component.literal("Calamity"))
                    .build())
            .summonData(SummonData.of(SoundRegistry.WONDER_OF_U_SUMMON))
            .build();

    /**
     * @param world level that owns this stand
     */
    public WonderOfUEntity(Level world) {
        super(StandTypeRegistry.WONDER_OF_U.get(), world);
        auraColors = new Vector3f[]{
                new Vector3f(0.75f, 0.55f, 0.35f),
                new Vector3f(0.55f, 0.35f, 0.2f),
                new Vector3f(0.9f, 0.75f, 0.45f),
                new Vector3f(0.4f, 0.25f, 0.15f),
        };
    }

    /**
     * Light follow-ups, pilot toggle while remote, and counter lockout in pilot mode.
     *
     * @param moveClass input that was just pressed
     * @return true when this method consumed the input
     */
    @Override
    public boolean initMove(MoveClass moveClass) {
        if (tryFollowUp(moveClass, MoveClass.LIGHT)) {
            return true;
        }
        if (moveClass == MoveClass.UTILITY && isRemote()) {
            togglePilotMode();
            ExampleAddon.LOGGER.info("Wonder of U left pilot mode");
            return true;
        }
        return super.initMove(moveClass);
    }

    /**
     * Keeps piloted Wonder of U noclip and within the configured leash.
     */
    @Override
    public void tick() {
        super.tick();
        idleOverride = isRemote();
        if (level().isClientSide()) {
            return;
        }
        if (isRemote()) {
            noPhysics = true;
            setNoGravity(true);
            LivingEntity user = getUser();
            if (user != null) {
                double max = WonderOfUBalance.PILOT_MAX_DISTANCE;
                if (distanceToSqr(user) > max * max) {
                    Vec3 back = user.position().add(user.getLookAngle().scale(2));
                    teleportTo(back.x, back.y, back.z);
                    ExampleAddon.LOGGER.info("Wonder of U pulled back to user leash");
                }
            }
        } else {
            noPhysics = false;
            setNoGravity(false);
        }
    }

    @Override
    public @NonNull WonderOfUEntity getThis() {
        return this;
    }

    @Override
    protected State[] getStateValues() {
        return State.values();
    }

    @Override
    public State getBlockState() {
        return State.BLOCK;
    }

    /**
     * Animation states mapped to the dedicated Wonder of U clips.
     */
    public enum State implements StandAnimationState<WonderOfUEntity> {
        IDLE(AzCommand.create(ExampleAddon.BASE_CONTROLLER, "idle", AzPlayBehaviors.LOOP)),
        LIGHT(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "light", AzPlayBehaviors.PLAY_ONCE)),
        LIGHT_FOLLOWUP(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "light_followup", AzPlayBehaviors.PLAY_ONCE)),
        SWEEP(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "cane_swing", AzPlayBehaviors.PLAY_ONCE)),
        BLOCK(AzCommand.create(ExampleAddon.BASE_CONTROLLER, "block", AzPlayBehaviors.LOOP)),
        HEAVY(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "burst", AzPlayBehaviors.PLAY_ONCE)),
        BARRAGE(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "barrage", AzPlayBehaviors.LOOP)),
        COUNTER(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "block_hold", AzPlayBehaviors.LOOP)),
        COUNTER_MISS(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "light", AzPlayBehaviors.PLAY_ONCE)),
        COUNTER_HIT(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "grab_throw_up", AzPlayBehaviors.PLAY_ONCE)),
        RAIN(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "reach", AzPlayBehaviors.PLAY_ONCE)),
        OBLADI(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "itemthrow", AzPlayBehaviors.PLAY_ONCE)),
        DODO(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "cane_swing", AzPlayBehaviors.PLAY_ONCE)),
        GRAB(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "grab_attack", AzPlayBehaviors.PLAY_ONCE)),
        GRAB_HIT(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "grab_attack", AzPlayBehaviors.PLAY_ONCE)),
        ULTIMATE(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "block_hold", AzPlayBehaviors.LOOP)),
        ULTIMATE_HIT(Attacks.createAnimationCommand(ExampleAddon.BASE_CONTROLLER, "grab_throw_up", AzPlayBehaviors.PLAY_ONCE)),
        PILOT(AzCommand.create(ExampleAddon.BASE_CONTROLLER, "standby_idle", AzPlayBehaviors.LOOP)),
        ITEM_TOSS_CHARGE(Attacks.createAnimationCommand(JCraft.BASE_CONTROLLER, "itemthrow_charge", AzPlayBehaviors.PLAY_ONCE)),
        ITEM_TOSS(Attacks.createAnimationCommand(JCraft.BASE_CONTROLLER, "itemthrow", AzPlayBehaviors.PLAY_ONCE));

        private final AzCommand animator;

        State(AzCommand animator) {
            this.animator = animator;
        }

        @Override
        public void playAnimation(WonderOfUEntity attacker) {
            animator.sendForEntity(attacker);
        }
    }
}
