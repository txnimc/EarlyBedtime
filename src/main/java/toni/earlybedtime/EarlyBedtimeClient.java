package toni.earlybedtime;

import toni.earlybedtime.platform.Platform;
import toni.earlybedtime.playtest.PlaytestChecks;

/** Client-only setup, called by each loader's client entry after {@link EarlyBedtime#init}. Never runs on a dedicated server. */
public final class EarlyBedtimeClient {
    private EarlyBedtimeClient() {
    }

    public static void init() {
        // Checks a playtest script can run with `java <name>` (dev/playtest/README.md). Registering is free; they only
        // run during a playtest. Add one for each feature you want checked from inside the game.
        PlaytestChecks.register("mod_loaded", () -> PlaytestChecks.result(Platform.get() != null,
            "platform " + (Platform.get() == null ? "missing" : Platform.get().loader())));
        // sleep <yes|no>: the player uses the bed at 2 -60 0 on the integrated server; did they fall asleep?
        PlaytestChecks.registerWithArgument("sleep", expected -> {
            var minecraft = net.minecraft.client.Minecraft.getInstance();
            var server = minecraft.getSingleplayerServer();
            var player = server.getPlayerList().getPlayer(minecraft.player.getUUID());
            boolean slept = server.submit(() -> {
                var level = player.level();
                var pos = new net.minecraft.core.BlockPos(2, -60, 0);
                var hit = new net.minecraft.world.phys.BlockHitResult(net.minecraft.world.phys.Vec3.atCenterOf(pos), net.minecraft.core.Direction.UP, pos, false);
                //? if >=1.21 {
                level.getBlockState(pos).useWithoutItem(level, player, hit);
                //?} else {
                /*level.getBlockState(pos).use(level, player, net.minecraft.world.InteractionHand.MAIN_HAND, hit);
                *///?}
                boolean asleep = player.isSleeping();
                if (asleep)
                    player.stopSleepInBed(true, true);
                return asleep;
            }).join();
            return PlaytestChecks.result(slept == expected.trim().equals("yes"), slept ? "fell asleep" : "could not sleep");
        });
        EarlyBedtime.LOG.info("{} client ready", EarlyBedtime.NAME);
    }
}
