package toni.earlybedtime.mixin;

//? if <26.1 {
/*import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import toni.earlybedtime.EarlyBedtime;
import toni.earlybedtime.SleepCheck;

// 1.x: during a sleep check, it is "not day" from the configured time on.
@Mixin(Level.class)
public class LevelMixin {
    @Inject(method = "isDay", at = @At("RETURN"), cancellable = true)
    private void earlybedtime$earlier(CallbackInfoReturnable<Boolean> cir) {
        if (SleepCheck.active && cir.getReturnValue() && EarlyBedtime.allowsSleepNow((Level) (Object) this))
            cir.setReturnValue(false);
    }
}
*///?}
