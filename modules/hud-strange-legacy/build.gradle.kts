plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma HUD: Strange Legacy")
    description.set("The Strange Legacy HUD style: the HUD of Strange Visuals 1.6.0.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
