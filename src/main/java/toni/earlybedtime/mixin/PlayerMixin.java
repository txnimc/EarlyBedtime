package toni.earlybedtime.mixin;

//? if <26.1 {
/*import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import toni.earlybedtime.SleepCheck;

// 1.x: every tick a sleeping player is woken up when it is day.
@Mixin(Player.class)
public class PlayerMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void earlybedtime$begin(CallbackInfo ci) {
        if ((Object) this instanceof ServerPlayer player)
            SleepCheck.active = player.isSleeping();
    }

    @Inject(method = "tick", at = @At("RETURN"))
    private void earlybedtime$end(CallbackInfo ci) {
        if ((Object) this instanceof ServerPlayer)
            SleepCheck.active = false;
    }
}
*///?}
