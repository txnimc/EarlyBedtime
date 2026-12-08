package toni.earlybedtime.foundation.config;

import toni.earlybedtime.EarlyBedtime;
import toni.lib.config.ConfigBase;
import toni.lib.config.ConfigType;

/** config/earlybedtime-common.toml, read and written by TxniLib's ConfigBase. */
public class AllConfigs {
    private static CCommon common;

    public static CCommon common() {
        return common;
    }

    public static void register() {
        if (common == null) common = ConfigBase.register(EarlyBedtime.MOD_ID, ConfigType.COMMON, CCommon::new);
    }
}
