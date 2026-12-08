package toni.earlybedtime.mixin;

//? if >=26.1 {
import net.minecraft.world.attribute.BedRule;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import toni.earlybedtime.EarlyBedtime;

/** 26.x: a bed that can be slept in "when dark" can also be slept in from the configured time on. */
@Mixin(BedRule.class)
public class BedRuleMixin {
    @Shadow @Final private BedRule.Rule canSleep;

    @Inject(method = "canSleep(Lnet/minecraft/world/level/Level;)Z", at = @At("RETURN"), cancellable = true)
    private void earlybedtime$earlier(Level level, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue() && this.canSleep == BedRule.Rule.WHEN_DARK && EarlyBedtime.allowsSleepNow(level))
            cir.setReturnValue(true);
    }
}
//?}
