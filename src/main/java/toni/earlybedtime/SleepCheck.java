package toni.earlybedtime;

/**
 * 1.x asks "is it day?" in the middle of the sleep checks (and in many other places, such as mobs burning). The
 * answer is only changed while a player is trying to sleep or is asleep: the mixins set this around those checks.
 * Server thread only.
 */
public final class SleepCheck {
    public static boolean active;

    private SleepCheck() {
    }
}
