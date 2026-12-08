package toni.earlybedtime.mixin;

//? if <26.1 {
/*import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import toni.earlybedtime.SleepCheck;

// 1.x: the check when a player gets into a bed.
@Mixin(ServerPlayer.class)
public class ServerPlayerMixin {
    @Inject(method = "startSleepInBed", at = @At("HEAD"))
    private void earlybedtime$begin(CallbackInfoReturnable<?> cir) {
        SleepCheck.active = true;
    }

    @Inject(method = "startSleepInBed", at = @At("RETURN"))
    private void earlybedtime$end(CallbackInfoReturnable<?> cir) {
        SleepCheck.active = false;
    }
}
*///?}
