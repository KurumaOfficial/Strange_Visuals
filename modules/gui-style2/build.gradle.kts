plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma GUI: Style 2")
    description.set("Click-menu style 2: the compact light menu.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
