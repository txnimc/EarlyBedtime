package toni.earlybedtime;

/** Client-only setup, called by each loader's client entry after {@link EarlyBedtime#init}. Never runs on a dedicated server. */
public final class EarlyBedtimeClient {
    private EarlyBedtimeClient() {
    }

    public static void init() {
        EarlyBedtime.LOG.info("{} client ready", EarlyBedtime.NAME);
    }
}
