package com.example.myjaddon.common.stand;

/**
 * Tunables for The Hand: The World.
 * Kept separate so the durations can be checked without starting Minecraft.
 */
public final class TheHandTheWorldBalance {
    /** Frozen-time length. 100 ticks is 5 seconds. */
    public static final int TIME_STOP_TICKS = 100;
    /** Requested freeze box, in blocks. JCraft's own box is 96. */
    public static final double TIME_STOP_RADIUS_BLOCKS = 100.0;
    /** JCraft timestop box used by {@code JCraft.beginTimestop}. */
    public static final double JCRAFT_TIMESTOP_BOX_BLOCKS = 96.0;
    /** Time Skip distance, matching The World's timeskip. */
    public static final double TIME_SKIP_BLOCKS = 14.0;
    /**
     * Timestop cooldown.
     * 20 seconds (400 ticks) shorter than The World's 1400.
     */
    public static final int TIME_STOP_COOLDOWN = 1000;
    /**
     * Windup before timestop starts.
     * One second (20 ticks) faster than The World's 45.
     */
    public static final int TIME_STOP_WINDUP = 25;
    /** Move length kept in step with the shorter windup. */
    public static final int TIME_STOP_MOVE_DURATION = 32;
    /** Cooldown copied from The World's timeskip. */
    public static final int TIME_SKIP_COOLDOWN = 300;
    /** Special 1 (V) erase true damage. */
    public static final float ERASE_DAMAGE = 12.0f;
    /**
     * Special 3 (T) grab-confirm erase true damage.
     * Same erase rules as special 1, higher player damage.
     */
    public static final float GRAB_ERASE_DAMAGE = 50.0f;
    /**
     * Special 2 (G) stomp barrage per-hit damage.
     * Six hits plus finisher should total {@link #STOMP_BARRAGE_TOTAL_DAMAGE}.
     */
    public static final float STOMP_BARRAGE_HIT_DAMAGE = 2.0f;
    /** Special 2 (G) stomp barrage last-hit damage. */
    public static final float STOMP_BARRAGE_FINISHER_DAMAGE = 12.0f;
    /** Special 2 (G) total damage across all hits. */
    public static final float STOMP_BARRAGE_TOTAL_DAMAGE =
            STOMP_BARRAGE_HIT_DAMAGE * 6.0f + STOMP_BARRAGE_FINISHER_DAMAGE;

    private TheHandTheWorldBalance() {
    }
}
