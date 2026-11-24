plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma HUD: Style 4")
    description.set("HUD style 4: dark shaded panels and Unbounded text.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
