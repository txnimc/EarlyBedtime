package toni.earlybedtime.playtest;

import ol1v3.comparator.api.CheckSet;

/**
 * Early Bedtime's playtest checks (dev/playtest/client/sleep.txt). Only part of dev runs, never of the release jar.
 */
public final class Checks implements CheckSet {
    @Override
    public void register() {
        // sleep <yes|no>: the player uses the bed at 2 -60 0 on the integrated server; did they fall asleep?
        ol1v3.comparator.api.Checks.registerWithArgument("sleep", expected -> {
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
            return ol1v3.comparator.api.Checks.result(slept == expected.trim().equals("yes"), slept ? "fell asleep" : "could not sleep");
        });
    }
}
