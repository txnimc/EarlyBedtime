package toni.earlybedtime.platform.fabric;

//? fabric {
import toni.earlybedtime.EarlyBedtimeClient;
import net.fabricmc.api.ClientModInitializer;

public final class FabricClientEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EarlyBedtimeClient.init();
    }
}
//?}
