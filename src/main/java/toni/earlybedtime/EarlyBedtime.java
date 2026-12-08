package toni.earlybedtime;

import net.minecraft.world.level.Level;
import toni.earlybedtime.foundation.config.AllConfigs;
import toni.earlybedtime.platform.Platform;
import toni.earlybedtime.playtest.PlaytestBoot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Common entry point. Every loader's entry class (platform/<loader>) calls {@link #init} first, on the client and on
 * a dedicated server. Keep loader-specific code out of here: ask {@link Platform#get()} for what differs.
 */
public final class EarlyBedtime {
    public static final String MOD_ID = "earlybedtime";
    public static final String NAME = "Early Bedtime";
    public static final Logger LOG = LoggerFactory.getLogger(NAME);

    private EarlyBedtime() {
    }

    public static void init(Platform platform) {
        Platform.set(platform);
        PlaytestBoot.init();
        AllConfigs.register();
        LOG.info("{} loaded on {}", NAME, platform.loader());
    }

    /** The time of day from which vanilla lets players sleep in clear weather. */
    private static final long VANILLA_SLEEP_TIME = 12542;

    /**
     * True in the overworld between the configured time and the time vanilla allows sleeping anyway: the game is
     * then told that it is dark enough to sleep. Server side only.
     */
    public static boolean allowsSleepNow(Level level) {
        if (level.isClientSide() || level.dimension() != Level.OVERWORLD)
            return false;

        //? if >=26.1 {
        long time = level.getOverworldClockTime() % 24000L;
        //?} else {
        /*long time = level.getDayTime() % 24000L;
        *///?}
        return time >= AllConfigs.common().sleepTime.get() && time <= VANILLA_SLEEP_TIME + 500;
    }
}
