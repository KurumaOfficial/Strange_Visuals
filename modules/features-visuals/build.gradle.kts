plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Features: Visuals")
    description.set("Visual features drawn into the world: block highlight, hitboxes, hats, circles, trails and target marks.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}

loom {
    accessWidenerPath.set(file("src/main/resources/kuruma_features_visuals.accesswidener"))
}
