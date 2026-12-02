import dev.kuruma.gradle.kurumaStyleSelection

plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Core")
    description.set("Runtime implementations of the Kuruma API contracts.")
}

dependencies {
    api(project(path = ":modules:api", configuration = "namedElements"))
}

// The styles this build offers (ADR-0365): the properties kuruma_gui_styles, kuruma_hud_styles,
// kuruma_start_styles and kuruma_styles pick them; none given means every style. The choice is packed
// into the core as dev/kuruma/core/style/build_styles.json with its hash, which the root fabric.mod.json
// repeats (ADR-0366). The runtime registers no style outside it.
val styleSelection = kurumaStyleSelection()
val stylesOutput = layout.buildDirectory.dir("generated/styles")

val generateBuildStyles = tasks.register("generateBuildStyles") {
    val json = styleSelection.json()
    inputs.property("styles", json)
    outputs.dir(stylesOutput)
    doLast {
        val target = stylesOutput.get().file(dev.kuruma.gradle.StyleSelection.RESOURCE).asFile
        target.parentFile.mkdirs()
        target.writeText(json, Charsets.UTF_8)
    }
}

sourceSets.named("main") {
    resources.srcDir(generateBuildStyles.map { stylesOutput.get() })
}
