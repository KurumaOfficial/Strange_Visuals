plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma HUD: Strange")
    description.set("Strange Legacy, Strange 2.0 and Strange Classic HUD layouts.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
