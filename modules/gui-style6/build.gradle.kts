plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma GUI: Style 6")
    description.set("Click-menu style 6: one panel, a movable dock and settings popovers.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
