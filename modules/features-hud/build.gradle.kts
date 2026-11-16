plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Features: HUD")
    description.set("HUD features: the data of every HUD element. Styles draw them; these features never do.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
}

loom {
    accessWidenerPath.set(file("src/main/resources/kuruma_features_hud.accesswidener"))
}
