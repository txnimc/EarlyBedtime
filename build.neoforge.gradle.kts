// NeoForge (1.20.5+ and 26.x) with ModDevGradle. Mojang names at runtime: nothing to remap.
plugins {
    id("net.neoforged.moddev")
}

val t = ModTarget(project, stonecutter.current.version, "neoforge")
t.configureCommon()

neoForge {
    version = t.prop("deps.neoforge")

    runs {
        register("client") {
            client()
            t.playtestSources?.let { sourceSet = it }
            gameDirectory = file("run/")
            programArguments.addAll(t.playtest.clientArgs)
            t.playtest.systemProperties.forEach { (k, v) -> systemProperty(k, v) }
        }
        register("server") {
            server()
            t.playtestSources?.let { sourceSet = it }
            gameDirectory = file("run/")
            programArguments.addAll(t.playtest.serverArgs)
            t.playtest.systemProperties.forEach { (k, v) -> systemProperty(k, v) }
        }
    }

    mods {
        register(t.modId) {
            sourceSet(sourceSets["main"])
            // the playtest checks (src/playtest) are part of the mod in dev runs
            t.playtestSources?.let { sourceSet(it) }
        }
    }
}

t.applyModHook()
