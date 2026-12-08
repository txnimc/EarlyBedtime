package toni.earlybedtime.platform.forge;

// Forge 1.20.1 (ModDevGradle Legacy). Later versions are NeoForge only.
//? forge {
/*import toni.earlybedtime.EarlyBedtime;
import toni.earlybedtime.EarlyBedtimeClient;
import toni.earlybedtime.platform.Platform;
import java.nio.file.Path;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;

@Mod(EarlyBedtime.MOD_ID)
public final class ForgeEntry implements Platform {
    public ForgeEntry() {
        EarlyBedtime.init(this);
        if (isClient()) EarlyBedtimeClient.init();
    }

    @Override
    public String loader() {
        return "forge";
    }

    @Override
    public boolean isClient() {
        return FMLEnvironment.dist == Dist.CLIENT;
    }

    @Override
    public Path gameDir() {
        return FMLPaths.GAMEDIR.get();
    }

    @Override
    public Path configDir() {
        return FMLPaths.CONFIGDIR.get();
    }

    @Override
    public boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }
}
*///?}
