plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma HUD: Soup")
    description.set("The Soup HUD style: draws every HUD element the way the reference client does.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
