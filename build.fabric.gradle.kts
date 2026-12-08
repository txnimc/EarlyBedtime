// Fabric on Minecraft 26.x: unobfuscated game, so no mappings and no remapping (Loom "no-remap").
plugins {
    id("net.fabricmc.fabric-loom")
}

val t = ModTarget(project, stonecutter.current.version, "fabric")
t.configureCommon()

dependencies {
    minecraft("com.mojang:minecraft:${t.mc}")
    implementation("net.fabricmc:fabric-loader:${t.prop("deps.fabric_loader")}")
}

loom {
    // the playtest checks (src/playtest) are part of the mod in dev runs
    t.playtestSources?.let { playtest ->
        mods {
            register(t.modId) {
                sourceSet(sourceSets["main"])
                sourceSet(playtest)
            }
        }
    }
    runs {
        named("client") {
            client()
            t.playtestSources?.let { source(it) }
            runDir = "run"
            programArgs(t.playtest.clientArgs)
            t.playtest.systemProperties.forEach { (k, v) -> property(k, v) }
        }
        named("server") {
            server()
            t.playtestSources?.let { source(it) }
            runDir = "run"
            programArgs(t.playtest.serverArgs)
            t.playtest.systemProperties.forEach { (k, v) -> property(k, v) }
        }
    }
}

t.applyModHook()
