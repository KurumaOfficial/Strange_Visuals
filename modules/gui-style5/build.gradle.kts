plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma GUI: Style 5")
    description.set("Click-menu style 5: a window of feature tiles with a profile, pinned settings and a category dock, a category panel layout and their overlays.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
