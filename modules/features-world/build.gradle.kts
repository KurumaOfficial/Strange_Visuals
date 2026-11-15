plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Features: World")
    description.set("World and particle features: fog, brightness, time, light and the rest of the world group.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
}
