plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Render")
    description.set("Modern Blaze3D pipelines and render primitives for Kuruma.")
}

loom {
    accessWidenerPath.set(file("src/main/resources/kuruma_render.accesswidener"))
}

dependencies {
    implementation(project(mapOf("path" to ":modules:api", "configuration" to "namedElements")))
}
