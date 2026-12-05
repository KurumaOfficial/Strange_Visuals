plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Features: Client")
    description.set("Client-side features: input, language, style switching, theme and the others that belong to the client itself.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
}

loom {
    accessWidenerPath.set(file("src/main/resources/kuruma_features_client.accesswidener"))
}

// The link to the animated New Year picture of the Discord status (ADR-0477) is fixed when the mod is built: the
// discord_newyear_picture property of gradle.properties is packed as assets/kuruma/presence/pictures.properties.
// An empty property leaves the link out, and the status uses the picture uploaded to the application.
val newYearPicture = providers.gradleProperty("discord_newyear_picture").orElse("")
val picturesOutput = layout.buildDirectory.dir("generated/presence")

val generatePresencePictures = tasks.register("generatePresencePictures") {
    inputs.property("newYearPicture", newYearPicture)
    outputs.dir(picturesOutput)
    doLast {
        val link = newYearPicture.get().trim()
        if (link.isNotEmpty() && !link.startsWith("https://")) {
            throw GradleException("discord_newyear_picture must be an https address, not '$link'")
        }
        val target = picturesOutput.get().file("assets/kuruma/presence/pictures.properties").asFile
        target.parentFile.mkdirs()
        target.writeText("# Made by the build from gradle.properties (ADR-0477).\nnewyear=$link\n", Charsets.UTF_8)
    }
}

sourceSets.named("main") {
    resources.srcDir(generatePresencePictures.map { picturesOutput.get() })
}
