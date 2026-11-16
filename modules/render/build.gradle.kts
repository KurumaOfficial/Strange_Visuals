plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Render")
    description.set("GUI drawing for Kuruma: SDF shapes, TrueType text and classpath textures.")
}

loom {
    accessWidenerPath.set(file("src/main/resources/kuruma_render.accesswidener"))
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
}
